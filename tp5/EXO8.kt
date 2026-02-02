// Définition de l'enum DayOfWeek avec tous les jours
enum class DayOfWeek {
    LUNDI,
    MARDI,
    MERCREDI,
    JEUDI,
    VENDREDI,
    SAMEDI,
    DIMANCHE
}

// Fonction qui prend un DayOfWeek et affiche un message personnalisé
fun printDayMessage(day: DayOfWeek) {
    when(day) {
        DayOfWeek.LUNDI -> println("Lundi : début de la semaine")
        DayOfWeek.MARDI -> println("Mardi : on continue !")
        DayOfWeek.MERCREDI -> println("Mercredi : moitié de la semaine")
        DayOfWeek.JEUDI -> println("Jeudi : presque vendredi")
        DayOfWeek.VENDREDI -> println("Vendredi : presque le week-end")
        DayOfWeek.SAMEDI -> println("Samedi : jour de détente")
        DayOfWeek.DIMANCHE -> println("Dimanche : repos avant lundi")
    }
}

// Exemple d'utilisation
fun main() {
    for (day in DayOfWeek.values()) {
        printDayMessage(day)
    }
}
