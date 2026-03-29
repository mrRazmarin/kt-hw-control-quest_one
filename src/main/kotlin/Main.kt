fun main() {
    agoText(0)
    agoText(60)
    agoText(65)
    agoText(100000)
    agoText(200000)
}


fun getMinutes(minutes: Int): String {
    val lastTwo = minutes % 100
    val lastOne = minutes % 10

    return when (lastOne) {
        1 if lastTwo != 11 -> "минуту"
        in 2..4 if lastTwo !in 12..14 -> "минуты"
        else -> "минут"
    }
}

fun getHours(hours: Int): String {
    val lastTwo = hours % 100
    val lastOne = hours % 10

    return when (lastOne) {
        1 if lastTwo != 11 -> "час"
        in 2..4 if lastTwo !in 12..14 -> "часа"
        else -> "часов"
    }
}

fun agoText(seconds: Int) {
    when (seconds) {
        in 0..60 -> println("был(а) только что")

        in 61..3600 -> {
            val minutes = seconds / 60
            val minutesText = getMinutes(minutes)
            println("был(а) $minutes $minutesText назад")
        }

        in 3601..86400 -> {
            val hours = seconds / 3600
            val hoursText = getHours(hours)
            println("был(а) $hours $hoursText назад")
        }

        in 86401..172800 -> println("был(а) вчера")

        in 172801..259200 -> println("был(а) позавчера")

        else -> println("был(а) давно")
    }
}

