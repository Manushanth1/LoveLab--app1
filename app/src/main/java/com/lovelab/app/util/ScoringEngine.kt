package com.lovelab.app.util

import kotlin.math.abs

object ScoringEngine {

    fun calculateLoveScore(name1: String, name2: String): Int {
        val n1 = name1.trim().lowercase()
        val n2 = name2.trim().lowercase()
        if (n1.isEmpty() || n2.isEmpty()) return 0

        val combined = n1 + n2
        val loveCount = combined.count { it in "love" }
        val hash = (n1.hashCode().toLong() * 31 + n2.hashCode().toLong()).let { abs(it) }
        val base = ((loveCount * 7 + hash % 40) % 100).toInt()
        return (base + 15).coerceIn(5, 99)
    }

    fun calculateZodiacScore(name1: String, name2: String, sign1: String, sign2: String): Int {
        val compatibilityMap = mapOf(
            "Aries" to mapOf("Aries" to 70, "Leo" to 90, "Sagittarius" to 88, "Gemini" to 75, "Aquarius" to 78, "Libra" to 65, "Taurus" to 55, "Cancer" to 50, "Virgo" to 45, "Scorpio" to 60, "Capricorn" to 48, "Pisces" to 58),
            "Taurus" to mapOf("Taurus" to 72, "Virgo" to 90, "Capricorn" to 88, "Cancer" to 80, "Pisces" to 78, "Scorpio" to 70, "Aries" to 55, "Gemini" to 50, "Leo" to 60, "Libra" to 58, "Sagittarius" to 45, "Aquarius" to 48),
            "Gemini" to mapOf("Gemini" to 68, "Libra" to 90, "Aquarius" to 85, "Aries" to 75, "Leo" to 72, "Sagittarius" to 65, "Taurus" to 50, "Cancer" to 55, "Virgo" to 52, "Scorpio" to 48, "Capricorn" to 45, "Pisces" to 58),
            "Cancer" to mapOf("Cancer" to 75, "Scorpio" to 92, "Pisces" to 90, "Taurus" to 80, "Virgo" to 78, "Capricorn" to 60, "Aries" to 50, "Gemini" to 55, "Leo" to 58, "Libra" to 48, "Sagittarius" to 45, "Aquarius" to 52),
            "Leo" to mapOf("Leo" to 70, "Aries" to 90, "Sagittarius" to 92, "Gemini" to 72, "Libra" to 75, "Aquarius" to 65, "Taurus" to 60, "Cancer" to 58, "Virgo" to 55, "Scorpio" to 52, "Capricorn" to 48, "Pisces" to 50),
            "Virgo" to mapOf("Virgo" to 72, "Taurus" to 90, "Capricorn" to 92, "Cancer" to 78, "Scorpio" to 80, "Pisces" to 62, "Aries" to 45, "Gemini" to 52, "Leo" to 55, "Libra" to 58, "Sagittarius" to 50, "Aquarius" to 48),
            "Libra" to mapOf("Libra" to 68, "Gemini" to 90, "Aquarius" to 88, "Leo" to 75, "Sagittarius" to 72, "Aries" to 65, "Taurus" to 58, "Cancer" to 48, "Virgo" to 58, "Scorpio" to 60, "Capricorn" to 52, "Pisces" to 55),
            "Scorpio" to mapOf("Scorpio" to 72, "Cancer" to 92, "Pisces" to 90, "Virgo" to 80, "Capricorn" to 82, "Taurus" to 70, "Aries" to 60, "Gemini" to 48, "Leo" to 52, "Libra" to 60, "Sagittarius" to 55, "Aquarius" to 50),
            "Sagittarius" to mapOf("Sagittarius" to 70, "Aries" to 88, "Leo" to 92, "Libra" to 72, "Aquarius" to 78, "Gemini" to 65, "Taurus" to 45, "Cancer" to 45, "Virgo" to 50, "Scorpio" to 55, "Capricorn" to 52, "Pisces" to 58),
            "Capricorn" to mapOf("Capricorn" to 74, "Taurus" to 88, "Virgo" to 92, "Scorpio" to 82, "Pisces" to 75, "Cancer" to 60, "Aries" to 48, "Gemini" to 45, "Leo" to 48, "Libra" to 52, "Sagittarius" to 52, "Aquarius" to 55),
            "Aquarius" to mapOf("Aquarius" to 68, "Gemini" to 85, "Libra" to 88, "Aries" to 78, "Sagittarius" to 78, "Leo" to 65, "Taurus" to 48, "Cancer" to 52, "Virgo" to 48, "Scorpio" to 50, "Capricorn" to 55, "Pisces" to 58),
            "Pisces" to mapOf("Pisces" to 75, "Cancer" to 90, "Scorpio" to 90, "Taurus" to 78, "Capricorn" to 75, "Virgo" to 62, "Aries" to 58, "Gemini" to 58, "Leo" to 50, "Libra" to 55, "Sagittarius" to 58, "Aquarius" to 58)
        )
        val base = compatibilityMap[sign1]?.get(sign2) ?: 50
        val nameBonus = ((name1.length + name2.length) % 10) - 5
        return (base + nameBonus).coerceIn(5, 99)
    }

    fun calculateCrushScore(name1: String, name2: String): Int {
        val n1 = name1.trim().lowercase()
        val n2 = name2.trim().lowercase()
        if (n1.isEmpty() || n2.isEmpty()) return 0

        val vowels = "aeiou"
        val v1 = n1.count { it in vowels }
        val v2 = n2.count { it in vowels }
        val vowelRatio = if (n1.length + n2.length > 0) ((v1 + v2).toFloat() / (n1.length + n2.length) * 100).toInt() else 50
        val charMatch = n1.toSet().intersect(n2.toSet()).size * 8
        val hash = abs((n1.hashCode().toLong() xor n2.hashCode().toLong()) % 25).toInt()
        return (vowelRatio + charMatch + hash).coerceIn(5, 99)
    }

    fun calculateKissScore(name1: String, name2: String): Int {
        val n1 = name1.trim().lowercase()
        val n2 = name2.trim().lowercase()
        if (n1.isEmpty() || n2.isEmpty()) return 0

        val consonants = "bcdfghjklmnpqrstvwxyz"
        val c1 = n1.count { it in consonants }
        val c2 = n2.count { it in consonants }
        val consonantMatch = (c1 * c2) % 40
        val lengthRatio = if (n1.length > n2.length) (n2.length.toFloat() / n1.length * 50).toInt()
        else (n1.length.toFloat() / n2.length * 50).toInt()
        val hash = abs((n1.reversed().hashCode().toLong() + n2.reversed().hashCode().toLong()) % 20).toInt()
        return (consonantMatch + lengthRatio + hash + 10).coerceIn(5, 99)
    }

    fun calculateFutureScore(name1: String, name2: String): Int {
        val n1 = name1.trim().lowercase()
        val n2 = name2.trim().lowercase()
        if (n1.isEmpty() || n2.isEmpty()) return 0

        val numerology1 = n1.sumOf { it.code } % 9 + 1
        val numerology2 = n2.sumOf { it.code } % 9 + 1
        val compatibility = abs(numerology1 - numerology2)
        val base = when (compatibility) {
            0 -> 90
            1 -> 85
            2 -> 78
            3 -> 70
            4 -> 65
            5 -> 55
            6 -> 50
            7 -> 45
            8 -> 40
            else -> 50
        }
        val nameHash = abs((n1.hashCode().toLong() * n2.hashCode().toLong()) % 15).toInt()
        return (base + nameHash).coerceIn(5, 99)
    }

    fun getMessage(score: Int, testType: String = "love", name1: String = "", name2: String = ""): String {
        // Special case for Future Together which uses unique logic
        if (testType == "future") {
             return getFutureMessage(score, name1, name2)
        }
        
        // Map testType to broad categories
        val category = getCategory(testType)

        return getGenZMessage(name1, name2, score, category)
    }

    private fun getCategory(testType: String): String {
        return when(testType) {
            "crush_calc", "secret_crush", "first_sight" -> "Crush"
            "love_calc", "best_couple", "soulmate", "truelove_timepass" -> "Soulmate"
            "husband_wife", "marriage", "proposal" -> "Marriage"
            "breakup", "toxic", "drama", "ex_back" -> "Breakup"
            "friendzone", "onesided", "college" -> "Friendzone"
            "cheating", "loyalty", "jealousy", "wholovesmore" -> "Cheating"
            else -> "Soulmate" // Default
        }
    }

    private fun getFutureMessage(score: Int, n1: String, n2: String): String {
        val name1 = n1.trim().replaceFirstChar { it.uppercase() }
        val name2 = n2.trim().replaceFirstChar { it.uppercase() }
        
        return when {
            score >= 90 -> "🚀 **The Unstoppable Power Couple!**\n\nThe Love Lab's future prediction for $name1 and $name2 is absolutely legendary. This isn't just a casual connection; you two have that rare, electric energy that makes other couples ask, 'How do they do it?' It’s a partnership built on telepathic understanding and shared ambition. The future sees $name1 and $name2 building an empire together, conquering goals side-by-side, and holding hands while taking over the world.\n\nYou act like a single, unbreakable unit. You finish each other’s sandwiches, know exactly what the other is thinking with just one look, and roast each other mercilessly without ever getting offended. While others struggle with awkward silence, $name1 and $name2 find it incredibly comfortable. You bring out the absolute best in each other. Basically, you’re the Beyonce and Jay-Z of your friend group, destined for greatness and long-lasting wealth. This connection is 100% end-game material, built to last a lifetime.\n\n✨ This result is generated for fun and entertainment purposes only."
            score >= 75 -> "🍕 **The 'Netflix & Chill' Soulmates!**\n\nThe future for $name1 and $name2 is looking incredibly cozy and warm. Your compatibility is the absolute best kind of love—the 'let’s order pizza, put on sweatpants, and ignore the entire world' kind of connection. You deeply understand each other’s weird habits and somehow find them adorable instead of annoying. This isn't a dramatic soap opera full of twists; it’s a feel-good sitcom where $name1 and $name2 are the main characters everyone roots for.\n\nThe future holds a massive amount of laughter, shared inside jokes that absolutely no one else in your friend group gets, and a level of comfort where you can both be your true, unfiltered selves. $name1 and $name2 don't need fancy, expensive dates to be happy; just being in the same room is enough to recharge both your batteries. You are destined to build a beautiful, peaceful life full of love, comfort, and zero unnecessary drama.\n\n✨ This result is generated for fun and entertainment purposes only."
            score >= 50 -> "🎭 **The Slow-Burn Rom-Com.**\n\nOkay, so maybe it’s not instant fireworks, but the Love Lab knows that the absolute best love stories are the ones that simmer slowly over time. The future for $name1 and $name2 is serving classic 'enemies to lovers' trope energy. There is plenty of witty banter, a little bit of friction, but undeniable underlying romantic tension that everyone else can clearly see.\n\nYour future together involves learning to compromise—mostly about what to watch on TV or where to eat—and discovering that your distinct differences actually make you much stronger as a team. It requires real emotional work to bridge the gap, sure, but the eventual payoff is a deep, earned connection that’s way more interesting than a boring, easy fairy tale. $name1 and $name2 are going to have an epic journey of growth, turning initial misunderstandings into a powerful, lasting bond that surprises everyone.\n\n✨ This result is generated for fun and entertainment purposes only."
            else -> "🎢 **The Wildcard Adventure.**\n\nBuckle up, because the future for $name1 and $name2 is a literal rollercoaster! The Love Lab predicts high highs, confusing lows, and absolutely never a dull moment between you two. The energy is wildly chaotic, but some people genuinely thrive on that adrenaline rush. You two trigger each other in ways that are both maddeningly frustrating and incredibly exciting.\n\nOne minute $name1 and $name2 are debating fiercely over something trivial, and the very next minute you’re planning a spontaneous, impulsive trip to Vegas. It’s a breathless, unpredictable adventure. Will you two burn bright and fast in a spectacular blaze of glory, or will you just keep surprising each other forever and eventually settle down? Either way, $name1 and $name2 are guaranteed to have a highly memorable ride that you will talk about for the rest of your lives. Proceed with caution and enjoy the absolute chaos.\n\n✨ This result is generated for fun and entertainment purposes only."
        }
    }


    private fun getGenZMessage(n1: String, n2: String, score: Int, category: String): String {
        val name1 = n1.trim().replaceFirstChar { it.uppercase() }
        val name2 = n2.trim().replaceFirstChar { it.uppercase() }

        val parts = when (category) {
            "Crush" -> getCrushContent(score, name1, name2)
            "Soulmate" -> getSoulmateContent(score, name1, name2)
            "Breakup" -> getBreakupContent(score, name1, name2)
            "Marriage" -> getMarriageContent(score, name1, name2)
            "Friendzone" -> getFriendzoneContent(score, name1, name2)
            "Cheating" -> getCheatingContent(score, name1, name2)
            else -> getSoulmateContent(score, name1, name2)
        }

        return """
            ${parts.hook}
            
            ${parts.explanation}
            
            ${parts.dynamic}
            
            😂 ${parts.humor}
            
            🔮 ${parts.prediction}
            
            ✨ This result is generated for fun and entertainment purposes only.
        """.trimIndent()
    }

    private fun getCrushContent(score: Int, n1: String, n2: String): MessageParts {
        return when (score) {
            in 81..100 -> MessageParts(
                hook = "🦋 **$score%?! SOMEONE CALL 911 BECAUSE THIS CRUSH IS ON FIRE!** 🔥",
                explanation = "The Love Lab algorithm literally short-circuited calculating the energy between $n1 and $n2. This isn't just a crush — this is a full-blown, heart-racing, can't-stop-smiling connection. The butterflies in $n1's stomach aren't just fluttering, they're doing backflips. This chemistry is off the charts.",
                dynamic = "When $n1 and $n2 are in the same room, the nervous energy is palpable. The eye contact lingers a beat too long, the texting is constant, and every notification makes someone's heart skip. $n2 probably doesn't even realize how much $n1 replays their conversations. The vibes are screaming 'this is the one.'",
                humor = "One of you is already practicing your wedding speech in the shower and the other has $n2's name saved with a heart emoji. No one is fooling anyone here.",
                prediction = "**$n1 will accidentally like $n2's photo from 47 weeks ago, and instead of being embarrassing, it'll actually start the greatest love story of your college years.** 💕"
            )
            in 61..80 -> MessageParts(
                hook = "👀 **$score% — The Vibe Check PASSED! There's Definitely Something Here!** ✅",
                explanation = "The Love Lab detected real, crackling energy between $n1 and $n2. The crush vibes are strong — not at the 'I can't breathe around them' level yet, but definitely at the 'I check if they've seen my story' level. The connection is building and $n1's heart rate quietly spikes whenever $n2's name pops up.",
                dynamic = "The dynamic here is classic will-they-won't-they. $n1 and $n2 vibe effortlessly — laughing at the same memes, texting naturally, and there's a subtle nervous energy when you're together. The eye contact says volumes. $n2 keeps finding excuses to be around $n1, and nobody is buying the 'just friends' act.",
                humor = "Stop overanalyzing that one emoji $n2 sent. Yes, it meant something. No, you shouldn't screenshot it and send it to your group chat. (But we know you already did.)",
                prediction = "**A totally 'accidental' meetup between $n1 and $n2 is coming soon — engineered entirely by the universe and your mutual friends.** ✨"
            )
            in 41..60 -> MessageParts(
                hook = "🤔 **$score%... The Signals Between $n1 and $n2 Are MIXED.**",
                explanation = "$n1, we need to talk. The energy between you and $n2 is confusing everyone — including you. The crush chemistry is there but stuck in the infamous 'talking stage' purgatory. One day $n2 is all heart-eyes and the next it's dry texts. The connection exists but needs a serious catalyst to ignite.",
                dynamic = "$n1 is quietly invested while $n2 is sending signals that require a cryptographer to decode. The texting is inconsistent — sometimes 3 AM deep convos, sometimes left on read for 6 hours. $n2 keeps $n1 in orbit but won't pull them in. The butterflies are confused and honestly, so is everyone watching.",
                humor = "$n1 is absolutely checking $n2's horoscope compatibility right now at 2 AM under the blanket. We see you.",
                prediction = "**Expect a hilariously awkward encounter near the coffee machine where $n1 spills something in front of $n2 — and it'll somehow be adorable.** ☕"
            )
            in 21..40 -> MessageParts(
                hook = "😬 **$score%... Oof. The Crush Struggle Is Real for $n1 and $n2.**",
                explanation = "The Love Lab ran the numbers twice hoping for a miracle. The crush energy between $n1 and $n2 is giving 'acquaintance who I find attractive' more than 'soulmate connection.' The butterflies exist but they're exhausted. The chemistry is trying but struggling like a phone on 2% battery.",
                dynamic = "$n1 and $n2 have their moments — a random laugh, an accidental eye lock across the lecture hall — but mostly it's awkward pauses and misread texts. The vibe is stuck in neutral. $n2 responds to $n1's stories with a thumbs up emoji, which is basically the kiss of death in crush language. Maybe better as classmates for now.",
                humor = "The energy right now is giving sibling vibes. That's not where you want to be $n1. Time for a strategy meeting with your besties.",
                prediction = "**$n1 and $n2 will bond over a bizarre mutual hatred of something specific — like cilantro or that one annoying professor — and it'll thaw the ice just a little.** 🧊"
            )
            else -> MessageParts(
                hook = "💀 **$score%... Rest in Peace to This Crush, $n1.** 🪦",
                explanation = "We're not sugarcoating this. The Love Lab tested every angle of $n1 and $n2's connection and the algorithm genuinely said 'no.' The crush chemistry is non-existent. It's like trying to start a fire with wet matches in a rainstorm. $n2 probably sees $n1 as a nice classmate and nothing more. Maybe better as classmates.",
                dynamic = "Picture this: $n1 overthinks every text to $n2 for 40 minutes, crafts the perfect message, hits send... and $n2 replies 'lol cool' after 3 hours. The vibe is painfully one-directional. $n2's energy toward $n1 is giving 'group project partner,' not romantic interest. The nervous butterflies never showed up.",
                humor = "Maybe just stay home, order pizza, and rewatch your comfort show $n1. At least Netflix won't leave you on read.",
                prediction = "**$n1 WILL find love — it's just probably not going to be with someone named $n2. The universe has other plans for both of you.** 🌌"
            )
        }
    }

    private fun getSoulmateContent(score: Int, n1: String, n2: String): MessageParts {
        return when (score) {
            in 81..100 -> MessageParts(
                hook = "💍 **$score%?! THE UNIVERSE LITERALLY BUILT $n1 AND $n2 FOR EACH OTHER!** ✨",
                explanation = "This is not a drill. The Love Lab's soulmate algorithm detected destiny-level energy between $n1 and $n2. The universe conspired across galaxies and timelines to bring you two together. This connection is written in the stars, coded into fate, and sealed by cosmic forces. $n1's soul recognized $n2 before your brains even caught up.",
                dynamic = "$n1 and $n2 are two halves of the same chaotic, beautiful whole. You complete each other's thoughts, protect each other's peace, and radiate a chemistry that makes everyone around you inspired or jealous. The energy is so intense it's almost terrifying — connections this deep don't come around twice. $n2 gets the unspoken parts of $n1 too.",
                humor = "You're the couple everyone secretly hates because you make love look easy. Your matching Halloween costumes will break Instagram every year.",
                prediction = "**$n1 and $n2 will finish each other's sentences at a dinner party and everyone will groan — but secretly wish they had what you have.** 💫"
            )
            in 61..80 -> MessageParts(
                hook = "🔥 **$score% — The Soulmate Energy Between $n1 and $n2 is UNDENIABLE!**",
                explanation = "The Love Lab's fate-detection system is going wild. $n1 and $n2 share a connection most people spend their entire lives searching for. The universe has put serious effort into aligning your paths. This isn't coincidence — it's destiny working overtime. The chemistry is real and the vibes are immaculate.",
                dynamic = "Here's what makes $n1 and $n2 special: you balance each other perfectly. One is the storm, the other is the calm after it. One panics about life, the other hands them a snack and says 'we'll figure it out.' $n2 brings out sides of $n1 nobody else sees, and $n1 gives $n2 a sense of home no place ever could.",
                humor = "$n1 and $n2 argue about where to eat for two hours, then end up at the same spot you always go. Every. Single. Time. And somehow it's still perfect.",
                prediction = "**Adopting a pet together is in the 3-year plan. Start arguing about whether it's a golden retriever or a cat named Sir Whiskers now.** 🐾"
            )
            in 41..60 -> MessageParts(
                hook = "🧩 **$score% — $n1 and $n2: A Soulmate Connection In Progress...**",
                explanation = "The Love Lab detected real potential. $n1 and $n2 have soulmate material, but at $score%, the connection needs nurturing. Think of it as a fixer-upper — the foundation is solid, the bones are good, but the universe is waiting for you both to put in the work. The fate is there; the effort needs to catch up. It could work with effort.",
                dynamic = "The dynamic between $n1 and $n2 is emotionally confusing in the best way. There's genuine love and chemistry under the surface, but you're both stubborn enough to let ego get in the way. $n1 wants to be vulnerable but is scared. $n2 wants to open up but deflects with humor. The connection deepens every time walls come down.",
                humor = "Couples therapy might be cheaper than $n1 and $n2's combined monthly boba and takeout bill. Just saying.",
                prediction = "**$n1 and $n2 will bond over assembling IKEA furniture together. You'll fight, almost break up over a missing screw, then laugh about it for years.** 🛋️"
            )
            in 21..40 -> MessageParts(
                hook = "📵 **$score%... The Soulmate Signal Between $n1 and $n2 is Weak.**",
                explanation = "Real talk: The Love Lab scanned the universe's database and the soulmate connection between $n1 and $n2 is giving static. The cosmic link exists, but it's buried under layers of miscommunication, bad timing, and different life chapters. Fate hasn't given up on you, but it's on a coffee break. The connection is weak but there's a slight hope twist.",
                dynamic = "$n1 is zigging while $n2 is zagging. You're reading different books on different pages in different libraries. When $n1 tries to connect, $n2 pulls back. When $n2 finally opens up, $n1 has emotionally checked out. The energy isn't bad — it's completely out of sync. The vibe between $n1 and $n2 needs a hard reset.",
                humor = "Compromise isn't just a vocabulary word from middle school $n1. It's a survival strategy that both you and $n2 are actively ignoring.",
                prediction = "**Expect a dramatic 'we need to talk' text that makes $n1's heart drop — turns out $n2 just wants to know who ate the last slice of pizza.** 🍕"
            )
            else -> MessageParts(
                hook = "🧊 **$score%... The Soulmate Verdict for $n1 and $n2? Not This Lifetime.** ❄️",
                explanation = "The Love Lab ran this test three times hoping it'd change. It didn't. The soulmate energy between $n1 and $n2 is at sub-zero temperatures. The universe tried to connect you and then filed an error report. The chemistry isn't just low — it's frozen solid. $n2's energy and $n1's energy exist on completely different wavelengths.",
                dynamic = "Putting $n1 and $n2 together romantically makes about as much sense as pineapple on pizza. The connection feels forced, the conversations are surface-level, and the vibes are giving 'polite strangers on a bus' rather than soulmates. The universe is actively keeping you apart. Maybe better as classmates honestly.",
                humor = "$n1 and $n2 would make incredible rivals in a reality show. Just not lovers. Not even a little bit.",
                prediction = "**$n1 and $n2 will both find happiness — separately. The universe has two different beautiful paths planned for each of you.** 🌈"
            )
        }
    }

    private fun getBreakupContent(score: Int, n1: String, n2: String): MessageParts {
        // High score = High Risk for Breakup/Toxic/Drama
        return when (score) {
            in 81..100 -> MessageParts(
                hook = "🚨 **$score%?! TOXIC SPILL DETECTED BETWEEN $n1 AND $n2!** 🚨",
                explanation = "The Love Lab's drama meter just shattered. The breakup risk between $n1 and $n2 is at DEFCON 1. The red flags aren't just flags — they're a full parade with matching outfits. The emotional stability here is as solid as a house of cards in a hurricane. Trust levels between $n1 and $n2? Critical.",
                dynamic = "The dynamic between $n1 and $n2 is volatile, explosive, and exhausting. Arguments don't get resolved — they get paused and reloaded. $n1 posts a vague story, $n2 takes it personally, and it's World War III in the DMs. The drama is through the roof and the trust is crumbling. Both are emotionally drained but too stubborn to walk away.",
                humor = "Your text thread should come with a content warning: 'Viewer discretion advised. Emotional damage may occur.' $n1 and $n2, take a breath.",
                prediction = "**A dramatic block-unblock-block cycle between $n1 and $n2 is starting in 3... 2... 1... followed by a 4 AM 'I miss you' text.** 📱"
            )
            in 61..80 -> MessageParts(
                hook = "🚩 **$score% — Warning Signs Are Flashing for $n1 and $n2.** ⚠️",
                explanation = "The Love Lab is raising serious flags. The breakup risk between $n1 and $n2 is elevated. The drama is spicy — too spicy. There's more game-playing than genuine communication, and the trust meter is slowly depleting. $n1 is emotionally invested while $n2 keeps creating unnecessary chaos. Stability is shaking.",
                dynamic = "$n1 and $n2 fight more than they breathe. Arguments start over nothing — a delayed reply, a wrong tone, a suspicious like — and escalate into theatrical productions. One day you're the most in-love couple on campus, the next $n2's stuff is in a box. The emotional rollercoaster between $n1 and $n2 needs a seatbelt.",
                humor = "Maybe try breathing? Communication is free and works better than the silent treatment. Just a suggestion from the Love Lab to $n1 and $n2.",
                prediction = "**A petty argument between $n1 and $n2 about an Instagram like from 2023 will spiral into a 3-day cold war.** 🥶"
            )
            in 41..60 -> MessageParts(
                hook = "⚖️ **$score% — $n1 and $n2 Are Walking on Eggshells.**",
                explanation = "The Love Lab sees a relationship at a crossroads. The breakup risk between $n1 and $n2 is moderate — it's not a burning building but you can smell the smoke. $n1 feels emotionally misunderstood and $n2 feels unheard. It's a classic stalemate. The frustration is building under forced smiles and the emotional confusion is real.",
                dynamic = "The trust between $n1 and $n2 is present but fragile. You avoid certain topics like landmines and keep conversations surface-level. The drama isn't loud — it's the silent kind, which is honestly worse. $n2 has been overthinking and $n1 has been withdrawing. The energy is tense and it could work with effort — or it could crack.",
                humor = "Silence is golden, unless it's the silent treatment. Then it's just passive-aggressive and exhausting for $n1, $n2, and all mutual friends.",
                prediction = "**$n1 and $n2 will make up after this rough patch — but the underlying issue will linger like a coffee stain on a white shirt.** ☕"
            )
            in 21..40 -> MessageParts(
                hook = "🛡️ **$score% — $n1 and $n2 Are in the Safe Zone!** 💚",
                explanation = "Good news from the Love Lab! The breakup risk between $n1 and $n2 is genuinely low. The connection is stable, the trust is solid, and the drama level is non-existent. Some might call it boring — but it's the good kind. The kind where $n1 feels safe and $n2 feels appreciated. The emotional stability here is enviable.",
                dynamic = "$n1 and $n2 have settled into a rhythm that just works. You communicate without raising voices, handle disagreements like adults, and the energy is warm and reliable. $n2 knows exactly how to calm $n1 down and vice versa. The trust between $n1 and $n2 is unshakable. The vibes are pure cozy comfort.",
                humor = "Fighting takes effort. Ordering pizza and watching a movie takes zero effort. $n1 and $n2 always choose pizza. That's actually elite relationship behavior.",
                prediction = "**$n1 and $n2 will grow old together, sitting on a porch, lovingly roasting each other's life choices, and complaining about the neighbors.** 🏡"
            )
            else -> MessageParts(
                hook = "🦄 **$score%?! $n1 and $n2 Are Basically Unbreakable!** 💪",
                explanation = "The Love Lab is genuinely stunned. The breakup risk between $n1 and $n2 is practically zero. Do you even fight? This is suspiciously healthy. The emotional trust is rock-solid, the drama is flatlined, and the connection is so stable it's boring other couples. $n1 and $n2 have achieved relationship nirvana.",
                dynamic = "The dynamic is sickeningly wholesome. $n1 and $n2 communicate openly, resolve conflicts maturely, and genuinely enjoy each other without toxic chaos. The energy is pure comfort — like a warm blanket on a rainy day. $n2 and $n1 are each other's safe space, biggest fans, and most honest critics.",
                humor = "$n1 and $n2 communicate so well it's actually kind of weird. You resolve arguments before they become arguments. Are you even human?",
                prediction = "**$n1 and $n2 will stay together forever just to prove every pessimist wrong — and honestly, you'll succeed.** 👑"
            )
        }
    }

    private fun getMarriageContent(score: Int, n1: String, n2: String): MessageParts {
        return when (score) {
            in 81..100 -> MessageParts(
                hook = "👰 **$score%?! SAVE THE DATE BECAUSE $n1 AND $n2 ARE END-GAME!** 🤵",
                explanation = "The Love Lab's marriage algorithm lit up like a Christmas tree. The compatibility between $n1 and $n2 isn't just strong — it's legacy material. The stars, the vibes, the values — everything aligns. This isn't puppy love; this is the real deal. $n1 and $n2 have the energy of two people who are building a life, not just sharing a moment. Wedding bells are basically ringing.",
                dynamic = "Picture this: $n1 and $n2 in a cozy house, debating paint colors for the bedroom. You've already mentally named your future kids and the dog. The connection runs deep — even your families see it. The life plans sync up perfectly, the chemistry is forever-tier, and $n2 looks at $n1 like they just won the lottery.",
                humor = "Your future kids are already embarrassing you in $n1's imagination and honestly? They're adorable chaos. Start saving for college now.",
                prediction = "**$n1 and $n2 will be that couple holding hands in the park at 80, making teenagers gag while tearing up with happiness.** 💕"
            )
            in 61..80 -> MessageParts(
                hook = "🏡 **$score% — $n1 and $n2? Certified Husband/Wife Material!** 💍",
                explanation = "The Love Lab officially approves. The marriage compatibility between $n1 and $n2 is seriously strong. This isn't a fairy tale — and that's actually better. It's a partnership built on mutual respect, shared values, and the kind of trust that survives a road trip with no phone charger. $n1 sees a real future with $n2 and the feeling is mutual.",
                dynamic = "$n1 and $n2 tackle life's curveballs together like a tag team. One handles the bills, the other handles emotional breakdowns and cooking. The life plans align — house, travel, maybe kids, or a golden retriever named something ridiculous. $n2 has already Googled wedding venues 'just for fun' and $n1 is secretly picking invitation fonts.",
                humor = "$n1 and $n2 survived a 6-hour road trip without killing each other. In marriage compatibility terms, that's basically a legal binding contract.",
                prediction = "**Expect either a proposal or a very serious conversation about joint bank accounts between $n1 and $n2 within the next 2 years.** 💰"
            )
            in 41..60 -> MessageParts(
                hook = "💍 **$score% — Marriage for $n1 and $n2? Maybe... Eventually.**",
                explanation = "The Love Lab sees potential but also question marks. The marriage compatibility between $n1 and $n2 is in the 'could work with effort' zone. The love is there, but the life plans? Still buffering. $n1 is dreaming of a beach wedding while $n2 is dreaming of a PlayStation 6. The connection is genuine but timelines need syncing. Emotional confusion is real.",
                dynamic = "The vibe between $n1 and $n2 regarding the future is confusing. One conversation you're planning trips, the next $n2 forgets an anniversary. $n1 wants more commitment and $n2 wants more freedom, and nobody is saying it out loud. The chemistry for today is great; compatibility for building a future needs work.",
                humor = "Don't rush the wedding planning. Divorce lawyers are expensive and they don't accept Venmo. Take it slow $n1 and $n2.",
                prediction = "**$n1 and $n2 will attend 5 weddings this year, awkwardly avoid eye contact during the bouquet toss, and argue about it on the drive home.** 💐"
            )
            in 21..40 -> MessageParts(
                hook = "🏃 **$score% — Runaway Bride/Groom Energy Between $n1 and $n2!**",
                explanation = "The Love Lab isn't saying 'never' but it's definitely saying 'not right now.' The marriage compatibility between $n1 and $n2 is too low for long-term commitments. You're barely surviving the dating stage — let's not involve a wedding planner and the government. $n1 and $n2 have fun together but the life-plan alignment is basically non-existent.",
                dynamic = "$n1 can't even get $n2 to commit to a restaurant, let alone a lifetime. Future planning conversations go nowhere — $n2 changes the subject when marriage comes up and $n1 pretends not to notice. The chemistry is there for a great situationship, but marriage requires a foundation $n1 and $n2 haven't built yet. A weak connection to the altar.",
                humor = "$n1 and $n2 can't agree on a movie genre. Imagine agreeing on a mortgage, a wedding venue, and baby names. Learn to share a Netflix account first.",
                prediction = "**$n1 and $n2 will be permanent roommates with 'benefits' — the benefit being shared rent and someone to call when there's a spider.** 🕷️"
            )
            else -> MessageParts(
                hook = "🚫 **$score%... Marriage Between $n1 and $n2? That's a Hard No.** ❌",
                explanation = "The Love Lab hates to be the bearer of bad news, but marriage between $n1 and $n2 is not on the cosmic menu. The connection isn't built for the long haul. $n1 and $n2 may have fun together, but when it comes to the big stuff — values, plans, vision — you're on completely different planets. Maybe better as classmates honestly.",
                dynamic = "The vibe between $n1 and $n2 is giving 'great first date, terrible 10-year plan.' $n1 imagines stability while $n2 hasn't thought that far ahead. The energy is fun and chaotic but lacks the depth and trust needed for lifelong commitment. The chemistry fizzles fast when real life hits hard.",
                humor = "Just thinking about the wedding seating chart — trying to merge $n1 and $n2's completely different worlds — is already giving everyone a migraine.",
                prediction = "**$n1 and $n2 will be great friends who laugh about 'that one time we almost dated' at each other's very different weddings.** 🎉"
            )
        }
    }
    
    private fun getFriendzoneContent(score: Int, n1: String, n2: String): MessageParts {
        // High score = High Risk of Friendzone (Bad for romance)
        return when (score) {
            in 81..100 -> MessageParts(
                hook = "🛑 **$score%?! $n1, You Are the CEO of the Friendzone!** 😭",
                explanation = "The Love Lab's romantic tension detector scanned $n1 and $n2 and found... nothing on $n2's end. The friendzone risk is maxed out. $n2 loves $n1 — like a sibling. Like a pet. Like a comfortable old sweater you never wear outside. The bestie energy is completely overwhelming any romance. Zero romantic tension detected.",
                dynamic = "$n1 puts in best-friend-of-the-year effort and $n2 responds with the enthusiasm of someone accepting a free sample. The dynamic is painfully one-sided. $n1 listens to $n2's relationship problems about OTHER people and dies inside each time. The romantic tension exists only in $n1's imagination. $n2 is completely oblivious to $n1's feelings.",
                humor = "You're the 'bestie' in $n2's bio and that's your official title now $n1. F in the chat. 🫡",
                prediction = "**$n1 will be the maid of honor/best man at $n2's wedding to someone else, giving a beautiful speech while slowly imploding inside.** 💔"
            )
            in 61..80 -> MessageParts(
                hook = "🚧 **$score% — $n1, You're Deep in the Friendzone with $n2. Sticky Situation.**",
                explanation = "The Love Lab detects complicated energy. $n1 is straddling the razor-thin line between 'trusted confidant' and 'romantic option.' $n2 relies on $n1 for emotional support and late-night venting — but romance? Not on their radar yet. $n1 is essentially the backup plan: appreciated but not desired romantically. Bestie energy vs romantic tension? Bestie is winning.",
                dynamic = "The dynamic is brutal: $n1 shows up for $n2 in every way and $n2 says things like 'you're the best person I know, I hope I find someone JUST like you.' The bestie energy from $n2 is strong; the romantic energy is on life support. $n1 is too available, too reliable, too 'nice' to register as a dating option for $n2.",
                humor = "You're 'too nice' $n1. That's the feedback. Stop being emotionally available 24/7 and maybe $n2 will finally wonder where you went.",
                prediction = "**A night out will lead to a dramatic confession from $n1 that makes things weird between you and $n2 for approximately 3 weeks and 4 days.** 🫣"
            )
            in 41..60 -> MessageParts(
                hook = "🤷 **$score% — The Vibe Between $n1 and $n2? Could Go Either Way.**",
                explanation = "The Love Lab is genuinely confused. The friendzone risk between $n1 and $n2 is a coin flip. Are you flirting? Are you just bored? Even the algorithm can't tell. The connection is right in the confusing middle ground where bestie energy and romantic tension are arm-wrestling. Nobody is winning. Emotional confusion level: maximum.",
                dynamic = "The dynamic between $n1 and $n2 is a masterclass in ambiguity. You talk every day, share memes, and have inside jokes nobody else gets — but is that friendship or more? $n1 occasionally says something flirty and $n2 laughs it off. $n2 touches $n1's arm while talking and $n1 loses their mind for 3 hours. The energy is undefined.",
                humor = "$n1 and $n2 are friends with 'potential.' But the potential has been 'pending' for 6 months now. This isn't the talking stage, it's the stalling stage.",
                prediction = "**One bold move from $n1 — just one — could flip everything with $n2. Or destroy the friendship entirely. No pressure. Choose wisely.** 🎲"
            )
            in 21..40 -> MessageParts(
                hook = "😏 **$score%! $n1 and $n2? That's NOT Just a Friendship. Stop Lying.** 🔥",
                explanation = "The Love Lab just exposed $n1 and $n2: the friendzone risk is LOW because there is way too much romantic tension to qualify as 'just friends.' The connection is dripping with unspoken chemistry. $n1 and $n2 are lying to themselves, their friends, and every dating app they still have downloaded. The romantic energy is undeniable.",
                dynamic = "'Just friends' don't look at each other like $n1 and $n2 do. They don't text at 2 AM about 'life.' They don't get jealous when the other mentions someone new. The dynamic is electrically charged — the only thing keeping you in the friendzone is fear. Every mutual friend sees it. Group hangouts are basically double dates with extra steps.",
                humor = "Just kiss already! The entire friend group has a group chat about when $n1 and $n2 will get together. The bet is at 47 bucks.",
                prediction = "**The 'best friend' label between $n1 and $n2 is about to expire. Upgrade to 'partner' imminent. Processing now...** 💘"
            )
            else -> MessageParts(
                hook = "💘 **$score%?! FRIENDZONE? WHAT FRIENDZONE? $n1 and $n2 Are MEANT TO BE!** 🥂",
                explanation = "The Love Lab literally laughed at $n1 and $n2 being 'just friends.' The friendzone risk is zero because what you two have is undeniably, overwhelmingly romantic. The connection is so deep, so electric, and so obvious that calling it a friendship is an insult to the chemistry radiating off both of you. Destiny-level connection right here.",
                dynamic = "$n1 and $n2 are already in a relationship — just haven't made it official. You finish each other's sentences, your playlists overlap 90%, you're each other's first call for good and bad news. The bestie energy transformed into full romantic energy ages ago. Nobody thinks you're 'just friends.' Not even your parents.",
                humor = "Get a room, $n1 and $n2. Seriously. The PDA is getting out of hand and your friend group is staging an intervention.",
                prediction = "**$n1 will skip the awkward dating phase entirely and move straight into the 'what's ours is ours' era with $n2. It's happening.** 🏠"
            )
        }
    }

    private fun getCheatingContent(score: Int, n1: String, n2: String): MessageParts {
        // High score = High Probability of Cheating
        return when (score) {
            in 81..100 -> MessageParts(
                hook = "🐍 **$score%?! RED FLAG CENTRAL BETWEEN $n1 AND $n2!** 🚩",
                explanation = "The Love Lab's loyalty scanner went into overdrive. Trust between $n1 and $n2 is in critical condition. The red flags aren't subtle — they're neon and flashing. Phones are being hidden, passwords are changing, and someone is evasive about their Tuesday evenings. The connection once built on honesty now feels like a game of secrets.",
                dynamic = "The dynamic is shady and $n1 knows it. $n2's behavior has shifted — fewer details about their day, more 'busy' excuses, and a phone permanently face down. The trust that $n1 and $n2 once shared is eroding. Loyalty should be easy, but right now it's the hardest part. The energy is suspicious and $n1's intuition is screaming red flags.",
                humor = "If $n2 says 'she's just a friend' or 'he's just a coworker' with that level of defensiveness? Yeah $n1... trust your gut, not their words.",
                prediction = "**$n1 will check $n2's location one night and see: 'Location Not Available.' That'll be a fun conversation.** 📍"
            )
            in 61..80 -> MessageParts(
                hook = "👀 **$score% — Something Between $n1 and $n2 Feels... Off.** 🔍",
                explanation = "The Love Lab's trust meter is flashing yellow. The loyalty between $n1 and $n2 isn't broken — but it's cracking. There's a wandering eye developing. Temptation is creeping in through late-night DMs and conversations that feel a bit too 'friendly.' The connection between $n1 and $n2 is being tested, and honesty is becoming optional.",
                dynamic = "$n1 or $n2 is getting emotionally bored. It's not full betrayal yet — but the micro-cheating is real. Liking certain photos too enthusiastically, texting someone 'just as a friend' at midnight, getting defensive about phone privacy. The trust between $n1 and $n2 is thinning. Red flags are there for anyone willing to look.",
                humor = "Micro-cheating is still cheating. It's just cheating in a smaller font. The loyalty meter between $n1 and $n2 needs a serious recharge.",
                prediction = "**A suspicious late-night notification on $n2's phone will cause a 72-hour interrogation from $n1. Buckle up.** 🔔"
            )
            in 41..60 -> MessageParts(
                hook = "⚖️ **$score% — Trust Between $n1 and $n2? It's 50/50 Right Now.**",
                explanation = "The Love Lab's honesty detector is reading mixed signals. Trust between $n1 and $n2 is balanced on a knife's edge. $n1 trusts $n2... mostly. But there are moments of doubt — a weird text, an unexplained absence, a story that doesn't add up. The loyalty isn't dead but it's definitely coughing. The emotional confusion is thick.",
                dynamic = "The vibe between $n1 and $n2 is grey-area territory. Nobody has crossed lines, but someone is standing dangerously close. $n2 has moments where their honesty feels rehearsed, and $n1 notices more than they let on. The energy is tense. Jealousy is bubbling and instead of addressing it, $n1 and $n2 are pretending everything is fine.",
                humor = "Jealousy is a disease. Get well soon $n1 and $n2. Maybe just talk about your insecurities instead of stalking each other's followers.",
                prediction = "**$n1 will snoop through $n2's phone one day and find... memes. Just memes. The relief will be indescribable but the guilt will last a week.** 😅"
            )
            in 21..40 -> MessageParts(
                hook = "🔒 **$score%! $n1 and $n2 Are LOCKED IN! Loyalty Level: Elite!** 💪",
                explanation = "Great news from the Love Lab! Cheating probability between $n1 and $n2 is genuinely low. The trust is strong, the loyalty is real, and the connection is airtight. $n1 and $n2 are too obsessed with each other to notice anyone else exists. Red flags? Non-existent. The energy here is safe, secure, and sweeter than combined dessert orders.",
                dynamic = "$n1 and $n2 share everything — passwords, locations, the last slice of pizza. The loyalty isn't performative; it's genuine. $n2 could be surrounded by 100 attractive people and still only have eyes for $n1. That's not just trust — that's devotion. The vibe is exclusively 'ride or die' between $n1 and $n2.",
                humor = "$n1 and $n2 share a brain cell. You couldn't cheat if you tried because $n1 literally knows where $n2 is at all times. It's... cute?",
                prediction = "**$n1 and $n2 will laugh at other couples' drama while eating ice cream in bed at 11 PM on a Tuesday. Peak loyalty energy.** 🍦"
            )
            else -> MessageParts(
                hook = "🛡️ **$score%?! $n1 AND $n2 DEFINE LOYALTY! RIDE OR DIE ENERGY!** 👑",
                explanation = "The Love Lab has never seen loyalty scores this strong. Trust between $n1 and $n2 is absolutely unbreakable. Cheating isn't just unlikely — it doesn't exist in your vocabulary. $n1 and $n2 have built a connection so deep, so secure, and so genuine that the concept of betrayal is laughable. This is destiny-level commitment.",
                dynamic = "$n1 would help $n2 hide a body (hypothetically, for legal reasons). That's the level of loyalty. The energy is pure, unwavering devotion. $n2 doesn't just love $n1 — they're fiercely protective. No DM could tempt, no ex could interfere, no outside force could break what $n1 and $n2 have built. Diamond-tier trust.",
                humor = "$n1 and $n2 are so inseparable it's borderline codependent. But the world is harsh and you found safety in each other. We absolutely stan.",
                prediction = "**$n1 and $n2 will be together until the heat death of the universe. When the sun explodes, you'll be holding hands saying 'at least we had the vibes.'** ☀️"
            )
        }
    }

    private data class MessageParts(
        val hook: String,
        val explanation: String,
        val dynamic: String,
        val humor: String,
        val prediction: String
    )


    fun getFuturePredictions(name1: String, name2: String, score: Int): List<String> {
        val n1 = name1.trim().replaceFirstChar { it.uppercase() }
        val n2 = name2.trim().replaceFirstChar { it.uppercase() }
        val seed = abs(name1.hashCode().toLong() + name2.hashCode().toLong())
        val months = listOf("January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December")
        val monthName = months[((seed % 12).toInt())]
        
        return when {
            score >= 80 -> listOf(
                "🐶 **The Ultimate Pet Parent Era:**\nIn $monthName, $n1 and $n2 are going to have a profoundly serious, slightly hilarious conversation about adopting a pet. It starts innocently enough—scrolling through adoption apps on a lazy Sunday—but quickly escalates into a full-scale debate over whether a golden retriever or an aloof rescue cat fits your combined aesthetic. $n1 will probably want something energetic, while $n2 advocates for low maintenance. This isn't just about a pet, though; it’s the beautiful, terrifying first step toward building a very real life together. The compromises you make over feeding schedules and morning walk duties will prove that your partnership is built on solid ground. By the end of it, you’ll not only have a furry new best friend, but a deeper, unshakable trust in your ability to parent as a perfectly synchronized team.",
                "✈️ **The Disaster-Turned-Romance Trip:**\nFast forward to a highly anticipated vacation that goes completely off the rails. We're talking missed connections, lost luggage, and a hotel that looks nothing like the pictures. For most couples, this is a breaking point. But for $n1 and $n2? It’s peak romance. Instead of screaming at each other in the airport lobby, $n1 will find a ridiculous silver lining, and $n2 will manage to buy terrible snacks that somehow save the mood. You will end up sitting on a curb at 2 AM, eating stale chips and laughing until your ribs hurt. This trip will become the legendary story you tell at every dinner party, proving that as long as $n1 and $n2 are together, even an absolute catastrophe is just another hilariously perfect memory you wouldn't trade for anything.",
                "🏡 **The Shared Empire Checkpoint:**\nFriends will stop inviting $n1 or $n2 individually; you are now recognized by the universe as an unbreakable singular entity, a true power couple. You’ll find yourselves casually browsing real estate listings in neighborhoods you can't quite afford yet, but the conversations will shift from 'imagine if' to 'when we do this.' $n1 will fall in love with a wrap-around porch, while $n2 mentally plans where the massive TV will go. You’ll start subconsciously merging your aesthetics, developing inside jokes that serve as a secret language, and making five-year plans that fit together like a custom puzzle. Others will look at $n1 and $n2 and wonder how you two manage to make long-term commitment look so effortlessly glamorous and undeniably fun."
            )
            score >= 60 -> listOf(
                "🛋️ **The Great Furniture Assembly Test:**\nSometime around $monthName, $n1 and $n2 will decide to buy a criminally complicated piece of flat-pack furniture. It seems like a fun weekend project, right? Wrong. It will be the ultimate relationship test. $n1 will confidently throw away the instructions, while $n2 tries to organize the screws alphabetically. Three hours in, surrounded by particle board and missing an Allen wrench, tensions will rise. But just when it seems like all hope is lost, you'll crack a joke, order a massive pizza, and finally figure out that piece 'C' was actually upside down the whole time. Completing this atrocity of a bookshelf together will give $n1 and $n2 a profound sense of accomplishment, proving that your teamwork can survive literally any minor inconvenience.",
                "📱 **The Ultimate Digital Trust Milestone:**\nThere will come a moment when $n1's phone dies right as they need to look something up, and $n2 wordlessly hands over their unlocked phone. It’s a seemingly small gesture, but it’s the modern equivalent of handing over the keys to your soul. This absolute lack of digital boundaries shows a rare, beautiful level of comfort. You’ll start ruining each other’s algorithms—$n1’s feed will suddenly feature $n2’s bizarre niche interests, and neither of you will mind. Furthermore, you will happily share location tracking simply so $n1 knows exactly when to start the pizza order because $n2 is three blocks away. This effortless integration of your daily lives is the quiet, solid foundation of a lasting romance.",
                "🗣️ **The Unspoken Telepathy Upgrade:**\nYou will attend a crowded, incredibly boring party, and something absurd will happen. $n1 will catch $n2's eye across the room, and without a single word spoken, a complete, highly judgmental conversation will take place. This telepathic link is the hallmark of your deep connection. You’ll intuitively know when $n2 is socially drained and needs rescuing, or when $n1 is secretly craving fast food on the drive home. You’ll start finishing each other's sentences so often that it actually starts to annoy your mutual friends. This silent emotional syncing means that $n1 and $n2 have moved past the awkward guessing phase of dating and entered a comfortable, incredibly secure space where you just purely get each other."
            )
            score >= 40 -> listOf(
                "🌡️ **The Eternal Thermostat War:**\nIn $monthName, the weather will change, and the battle lines will be drawn. $n1 will want the room to feel like a tropical resort, while $n2 insists it should replicate an arctic tundra for 'optimal sleeping conditions.' It will become a hilarious, ongoing feud. $n1 will sneakily bump the dial up by two degrees, only for $n2 to dramatically shiver and turn it back down an hour later. Eventually, this war ends in the best possible compromise: $n2 gets the cold room, and $n1 uses $n2 as a human space heater under a mountain of heavy blankets. It’s exactly this kind of everyday friction—and the creative, cozy solutions you find together—that will keep the spark between $n1 and $n2 alive and burning bright.",
                "🤔 **The Vulnerability Breakthrough:**\nA slightly uncomfortable, incredibly necessary 'we need to talk' moment is coming. Maybe $n1 gets defensive about something silly, or $n2 withdraws after a long week. Instead of letting it fester, one of you will bravely break the ice. It’s going to feel scary for about five minutes, but the resulting conversation will be transformative. $n1 will realize why $n2 reacts a certain way, and vice versa. By choosing absolute honesty over polite surface-level chatter, you’ll unlock a new tier of intimacy. This breakthrough will prove that your relationship isn’t just for the fun, easy days; $n1 and $n2 have the emotional maturity and the desire to actually put in the work required to build something real.",
                "🎁 **The Hilariously Bad Gift Incident:**\nSomeone is going to completely bomb an anniversary or birthday gift. $n1 might buy $n2 something so bafflingly unrelated to their interests that it becomes an instant legend. There will be a moment of stunned silence when the wrapping paper comes off, followed by a sudden burst of uncontrollable laughter. Instead of being offended, $n2 will find the genuine, albeit misguided, effort absolutely endearing. You will keep this terrible gift on a shelf forever as a monument to how well you handle misunderstandings. It’s moments like these that teach $n1 and $n2 not to take yourselves so seriously, proving that the ability to laugh at your own failures is the secret ingredient to a happy relationship."
            )
            else -> listOf(
                "🎢 **The Emotional Rollercoaster Era:**\nGet ready, because $monthName is going to bring intense waves. $n1 and $n2 run extremely hot and cold. You’ll have a spectacular, cinematic disagreement over something as trivial as how to properly load a dishwasher, which will ironically lead to one of the most passionate, romantic weekends you’ve ever had. This dynamic is undeniably exhausting, but neither $n1 nor $n2 can deny the magnetic pull you have on each other. You trigger each other's deepest insecurities but also ignite your wildest passions. The challenge for your future is figuring out how to transform this chaotic, adrenaline-fueled energy into something sustainable before you both completely burn out. Until then, enjoy the incredibly wild ride.",
                "🦁 **The Boundaries Realization:**\nThere will come a crucial turning point where $n1 realizes they need a weekend entirely alone, or $n2 decides to pick up a hobby that involves zero couples time. At first, this will feel like a rejection and spark a little panic. However, it will actually be the thing that saves the connection. $n1 and $n2 are going to learn the hard way that missing each other is a vital part of wanting each other. Once you establish healthy independence, the time you *do* spend together will feel electric and intentional instead of suffocating. You are both fiercely independent souls, and recognizing that you don’t need to be attached at the hip will be your greatest breakthrough.",
                "❓ **The 'What Are We' Crossroads:**\nA seemingly harmless question from a well-meaning friend will force $n1 and $n2 into a corner. Are you exclusively dating? Are you just having fun? Is this going anywhere? The ambiguity that once felt exciting will suddenly feel heavy. You’re going to have a late-night, emotionally raw conversation where all the cards are finally put on the table. $n1 might reveal they want more, or $n2 might admit they are terrified of commitment. Whatever the outcome, this moment of absolute, terrifying clarity is necessary. It’s the make-or-break point that decides if $n1 and $n2 will try to build a chaotic but beautiful future, or finally peacefully go your separate ways."
            )
        }
    }

    fun generateDetailedReport(name1: String, name2: String, score: Int, testType: String = "love"): CompatibilityReport {
        val n1 = name1.trim().replaceFirstChar { it.uppercase() }
        val n2 = name2.trim().replaceFirstChar { it.uppercase() }
        val category = getCategory(testType)
        
        // Determine if High Score is Good (True) or Bad (False)
        val isPositiveTest = category !in listOf("Breakup", "Cheating", "Toxic")
        val isFriendzone = category == "Friendzone"

        return when {
            // HIGH SCORE LOGIC
            score >= 86 -> {
                if (isFriendzone) {
                    CompatibilityReport(
                        overallIndexTitle = "The Final Boss of Friendzones 🛡️",
                        chemistryScore = "Zero Kelvin. $n2 looks at $n1 the way someone looks at a comfortable chair. Extremely reliable, completely un-kissable.",
                        emotionalSync = "Tragically Sync'd. You immediately know exactly what they want... which is generally someone else.",
                        futureStability = "Aggressively Platonic. You are locked in terminal 'bro' status. Welcome to the permanent VIP friend lounge.",
                        strengthPoints = listOf("God-tier listener", "Elite chauffeur skills", "Premium emotional support"),
                        riskAreas = listOf("Chronic unrequited pining", "Funding all their coffee runs"),
                        personalizedAdvice = "$n1, babes, if you want out of this zone, you have to stop acting like their unpaid therapist and start acting like a snack.",
                        funPrediction = "You will definitely be asked to help them move furniture next weekend."
                    )
                } else if (!isPositiveTest) { // Breakup/Cheating High Score = BAD
                    CompatibilityReport(
                        overallIndexTitle = "Walking Red Flag Carnival 🎪",
                        chemistryScore = "Radioactive. $n1 and $n2 have the kind of blazing chemistry that usually requires a hazmat suit and an apology tour.",
                        emotionalSync = "Chaotic Evil. You communicate almost exclusively in dramatic sighs, misinterpreted texts, and 2 AM 'u up?' energy.",
                        futureStability = "Like a Jenga tower in an earthquake. Absolutely thrilling, guaranteed to collapse spectacularly.",
                        strengthPoints = listOf("Oscar-worthy arguments", "God-tier makeups", "Main character syndrome"),
                        riskAreas = listOf("Emotional bankruptcy", "Losing all your mutual friends"),
                        personalizedAdvice = "Look, $n1 and $n2: you're both hot and toxic. It's a vibe, but maybe consult a therapist before someone gets blocked again.",
                        funPrediction = "A public argument outside a Taco Bell that somehow ends in a passionate kiss."
                    )
                } else { // Soulmate/Crush High Score = GOOD
                    CompatibilityReport(
                        overallIndexTitle = "Dangerously Elite Soulmates 🔥",
                        chemistryScore = "Stupidly High. $n1 and $n2 are radiating so much raw flirtatious energy that it's actually offensive to single people nearby.",
                        emotionalSync = "Psychic. You essentially share one aggressively attractive brain. $n2 thinks it, $n1 says it.",
                        futureStability = "Diamond-Encrusted. Built to last longer than your weirdest inside jokes (and that’s saying something).",
                        strengthPoints = listOf("Shameless flirting", "Telepathic takeout orders", "Making everyone else jealous"),
                        riskAreas = listOf("Being too cute in public", "Forgetting other humans exist"),
                        personalizedAdvice = "$n1, you literally won the lottery with $n2. Keep the banter sharp and the compliments flowing.",
                        funPrediction = "Accidentally wearing matching outfits and somehow making it look like high fashion."
                    )
                }
            }
            // MID-HIGH SCORE (60-85)
            score >= 60 -> {
                if (isFriendzone) {
                    CompatibilityReport(
                        overallIndexTitle = "The Flirty Purgatory 🚧",
                        chemistryScore = "Spicy but Confused. You’re entirely too comfortable together, yet the sexual tension is thick enough to cut with a dull spoon.",
                        emotionalSync = "Suspiciously High. $n2 tells $n1 their deepest secrets, but still refers to you as 'my dude'. It's tragic.",
                        futureStability = "Excellent for Netflix sharing, terrifying for actual romance.",
                        strengthPoints = listOf("Elite inside jokes", "Unmatched meme sharing", "High-key flirting"),
                        riskAreas = listOf("Ruining a perfectly good friendship", "Staring respectfully for too long"),
                        personalizedAdvice = "$n1, the line between 'bestie' and 'soulmate' is currently drawn in chalk. Walk over it. Drop a wink. Cause some chaos.",
                        funPrediction = "A 'we are just friends' declaration interrupted by a very non-platonic gaze."
                    )
                } else if (!isPositiveTest) {
                     CompatibilityReport(
                        overallIndexTitle = "Spicy Red Flags 🌶️",
                        chemistryScore = "Rollercoaster Vibes. One minute you're practically eating each other's faces, the next someone is sleeping on the couch.",
                        emotionalSync = "Glitchy AF. Misunderstandings are basically your primary love language at this point.",
                        futureStability = "Currently held together by sheer stubbornness and phenomenal physical attraction.",
                        strengthPoints = listOf("Undeniable chemistry", "Surviving each other's moods", "Elite banter"),
                        riskAreas = listOf("Petty revenge tactics", "Taking subtweets personally"),
                        personalizedAdvice = "Look, $n1 and $n2: you both need to dial back the ego. Try holding hands instead of holding grudges.",
                        funPrediction = "A massive argument about who loves who more. (Spoiler: it’s a tie)."
                    )
                } else {
                     CompatibilityReport(
                        overallIndexTitle = "The Smirking Soulmates 😏",
                        chemistryScore = "High Voltage. undeniable spark between $n1 and $n2. You basically communicate in suggestive eyebrows and witty comebacks.",
                        emotionalSync = "Beautifully attuned. You know exactly what buttons to push to annoy, and exactly how to fix it immediately after.",
                        futureStability = "Solid Gold. You’ve got the foundation of a 50-year marriage and the energy of a freshman crush.",
                        strengthPoints = listOf("Flawless sarcasm", "Unmatched physical pull", "Actually liking each other"),
                        riskAreas = listOf("Roasting each other too hard in front of parents", "Bed-hogging"),
                        personalizedAdvice = "Keep the tension alive, $n2. Randomly buy $n1 their favorite snack, drop a cheesy pickup line, and watch them melt.",
                        funPrediction = "Arguing over who looks better today, then mutually agreeing both of you are 10s."
                    )
                }
            }
            // MID-LOW SCORE (30-59)
            score >= 30 -> {
                if (isFriendzone) {
                     CompatibilityReport(
                        overallIndexTitle = "The 'Accidental Hand Touch' Zone 🫣",
                        chemistryScore = "Simmering. Someone is definitely catching feelings. The 'just friends' act is cracking faster than a cheap phone screen.",
                        emotionalSync = "Syncing Up. You’re starting to rely on each other for way more than just deciding where to eat.",
                        futureStability = "Schrödinger’s Relationship. You are simultaneously friends and definitely more than friends.",
                        strengthPoints = listOf("Unspoken lingering glances", "Late night 'u awake?' texts", "Heavy curiosity"),
                        riskAreas = listOf("Being too chicken to make a move", "Overthinking literally everything"),
                        personalizedAdvice = "$n1, the universe is giving you a neon sign. Stop overthinking the consequences and just drop a ridiculously smooth compliment.",
                        funPrediction = "An awkwardly long hug that accidentally turns into a 30-minute deep conversation."
                    )
                } else if (!isPositiveTest) {
                     CompatibilityReport(
                        overallIndexTitle = "The Lukewarm Mess 😬",
                        chemistryScore = "Decent, but distractible. Like lukewarm coffee—it does the job, but nobody is truly excited about it.",
                        emotionalSync = "Buffering... You connect on big things but completely miss the small, vital details like pizza toppings.",
                        futureStability = "Fixable, assuming neither of you actually likes being petty. (Big assumption).",
                        strengthPoints = listOf("A lot of potential", "Occasional bursts of brilliance", "Both still trying"),
                        riskAreas = listOf("Getting bored", "Sending 'K' and meaning it"),
                        personalizedAdvice = "Spice it up! $n1 and $n2 are entirely too comfortable. Plan a date that literally forces you to work as a team.",
                        funPrediction = "A highly competitive Mario Kart race that almost ends in a real-life fistfight."
                    )
                } else {
                     CompatibilityReport(
                        overallIndexTitle = "The Slow Burn Seduction 🔥",
                        chemistryScore = "Warm & Steady. You aren't setting the house on fire... yet. But the kindling is stacked and $n2 brought the matches.",
                        emotionalSync = "A Beautiful Learning Curve. You are two totally different weirdos learning to be weird together.",
                        futureStability = "Promising, baby! It takes work, but you're both stubbornly into each other.",
                        strengthPoints = listOf("Complementary crazy", "Fierce loyalty", "Eager to learn"),
                        riskAreas = listOf("Accidental stubbornness", "Forgetting to actually flirt"),
                        personalizedAdvice = "$n1, remind $n2 why they like you. Be unabashedly cheesy. Flirt like you just met.",
                        funPrediction = "You'll have an epic argument that magically resolves into an incredibly romantic make-up session."
                    )
                }
            }
            // LOW SCORE (<30)
            else -> {
                if (isFriendzone) {
                    CompatibilityReport(
                        overallIndexTitle = "The Zero-Filter Besties 😜",
                        chemistryScore = "Negative chemistry. $n1 and $n2 know WAY too much about each other's embarrassing pasts to ever make it weird and romantic.",
                        emotionalSync = "Brutally Honest. You will absolutely tell each other if an outfit looks terrible. Soul-deep platonic love.",
                        futureStability = "Forever Besties. Not even a rogue tequila shot could make you cross this line.",
                        strengthPoints = listOf("Absolute lack of boundaries", "Elite wingman potential", "Knowing each other's fast food orders"),
                        riskAreas = listOf("Scaring off actual dates with your weird energy", "Codependency"),
                        personalizedAdvice = "Embrace the friendzone. $n2 is the peanut butter to $n1's jelly, and jelly shouldn't try to kiss peanut butter.",
                        funPrediction = "You'll definitely be giving a wildly inappropriate speech at each other's weddings."
                    )
                } else if (!isPositiveTest) { // Low Risk of Breakup = Good
                    CompatibilityReport(
                        overallIndexTitle = "Boringly Perfect 🛡️",
                        chemistryScore = "Wholesomely Steady. No drama, just uninterrupted peace. Some might call it boring, but you call it 'not needing therapy.'",
                        emotionalSync = "Perfectly Aligned. You trust each other implicitly. Absolutely zero games being played here.",
                        futureStability = "Titanium-Clad. It would take an actual asteroid to break this bond apart.",
                        strengthPoints = listOf("Unshakable trust", "Zen-like peace", "Absolute reliability"),
                        riskAreas = listOf("Forgetting how to flirt with each other", "Dressing identically"),
                        personalizedAdvice = "$n1, don't mistake peace for boredom. Also, maybe spontaneously kiss $n2 right now just to prove you are still spicy.",
                        funPrediction = "Growing old together on a porch, actively judging all your neighbors' lawn care choices."
                    )
                } else {
                     CompatibilityReport(
                        overallIndexTitle = "The 'Huh?' Connection 🤷",
                        chemistryScore = "Discordant. Like trying to fit a square peg into a round hole... while blindfolded. Pure chaos.",
                        emotionalSync = "Signal Lost. Explaining feelings repeatedly with zero breakthrough. $n2 is speaking French, $n1 is doing math.",
                        futureStability = "Fragile. It requires a total reinvention of how human beings interact.",
                        strengthPoints = listOf("It builds character", "Mutual confusion", "At least it's funny"),
                        riskAreas = listOf("Resentment buildup", "Talking completely past each other"),
                        personalizedAdvice = "$n1 and $n2, have you considered that you might actually be aliens from different planets? Proceed with intense curiosity and humor.",
                        funPrediction = "Likely to ghost each other momentarily after a bizarrely intense argument about how to properly pronounce 'Gif'."
                    )
                }
            }
        }
    }

    data class CompatibilityReport(
        val overallIndexTitle: String,
        val chemistryScore: String,
        val emotionalSync: String,
        val futureStability: String,
        val strengthPoints: List<String>,
        val riskAreas: List<String>,
        val personalizedAdvice: String,
        val funPrediction: String
    )

    val zodiacSigns = listOf(
        "Aries", "Taurus", "Gemini", "Cancer", "Leo", "Virgo",
        "Libra", "Scorpio", "Sagittarius", "Capricorn", "Aquarius", "Pisces"
    )
}
