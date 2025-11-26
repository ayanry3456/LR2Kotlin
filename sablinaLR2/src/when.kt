fun main() {
    println(agoToText(30))
    println(agoToText(90))
    println(agoToText(3 * 3600))
    println(agoToText(86400 + 60))
    println(agoToText(2 * 86400 + 3600))
    println(agoToText(5 * 86400))
}

fun agoToText(secondsAgo: Int): String {
    return when {
        secondsAgo <= 60 -> "только что"
        secondsAgo <= 60 * 60 -> {
            val minutes = secondsAgo / 60
            "$minutes ${minuteWord(minutes)} назад"
        }
        secondsAgo <= 24 * 3600 -> {
            val hours = secondsAgo / 3600
            "$hours ${hourWord(hours)} назад"
        }
        secondsAgo <= 2 * 86400 -> "вчера"
        secondsAgo <= 3 * 86400 -> "позавчера"
        else -> "давно"
    }
}

fun minuteWord(minutes: Int): String {
    return when {
        minutes % 100 in 11..14 -> "минут"
        minutes % 10 == 1 -> "минуту"
        minutes % 10 in 2..4 -> "минуты"
        else -> "минут"
    }
}

fun hourWord(hours: Int): String {
    return when {
        hours % 100 in 11..14 -> "часов"
        hours % 10 == 1 -> "час"
        hours % 10 in 2..4 -> "часа"
        else -> "часов"
    }
}