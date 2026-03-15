# =============================================================================
# Love Lab Android — Docker Build Environment
# =============================================================================
# This Dockerfile creates a reproducible Android build environment.
# Usage:
#   docker build -t lovelab-builder .
#   docker run --rm -v "$(pwd)":/app lovelab-builder ./gradlew assembleDebug
# =============================================================================

# ── Stage 1: Base Android SDK ────────────────────────────────────────────────
FROM eclipse-temurin:17-jdk-jammy AS android-base

LABEL maintainer="Love Lab Team"
LABEL description="Android build environment for Love Lab"

ENV ANDROID_HOME=/opt/android-sdk
ENV ANDROID_SDK_ROOT=${ANDROID_HOME}
ENV PATH=${PATH}:${ANDROID_HOME}/cmdline-tools/latest/bin:${ANDROID_HOME}/platform-tools

# Install system dependencies
RUN apt-get update && apt-get install -y --no-install-recommends \
    curl \
    unzip \
    git \
    wget \
    && rm -rf /var/lib/apt/lists/*

# Download and install Android command-line tools
RUN mkdir -p ${ANDROID_HOME}/cmdline-tools && \
    cd ${ANDROID_HOME}/cmdline-tools && \
    wget -q https://dl.google.com/android/repository/commandlinetools-linux-10406996_latest.zip -O cmdline-tools.zip && \
    unzip -q cmdline-tools.zip && \
    mv cmdline-tools latest && \
    rm cmdline-tools.zip

# Accept all SDK licenses
RUN yes | sdkmanager --licenses > /dev/null 2>&1

# Install required SDK components (matching build.gradle.kts)
RUN sdkmanager --install \
    "platform-tools" \
    "platforms;android-34" \
    "build-tools;34.0.0" \
    "extras;google;m2repository" \
    "extras;android;m2repository"

# ── Stage 2: Build the App ───────────────────────────────────────────────────
FROM android-base AS builder

WORKDIR /app

# Copy Gradle wrapper and configs first (for layer caching)
COPY gradle/ gradle/
COPY gradlew .
COPY gradlew.bat .
COPY build.gradle.kts .
COPY settings.gradle.kts .
COPY gradle.properties .
COPY local.properties* .

# Copy the rest of the project
COPY app/ app/
COPY config/ config/
COPY .editorconfig .

# Make gradlew executable
RUN chmod +x ./gradlew

# Pre-download Gradle and dependencies
RUN ./gradlew dependencies --no-daemon || true

# Default: Build debug APK
CMD ["./gradlew", "assembleDebug", "--no-daemon"]

# ── Stage 3: Lean output container (optional) ────────────────────────────────
FROM alpine:3.19 AS output

WORKDIR /output

# Copy built APKs from builder stage
COPY --from=builder /app/app/build/outputs/apk/ /output/apk/

CMD ["ls", "-la", "/output/apk/"]
