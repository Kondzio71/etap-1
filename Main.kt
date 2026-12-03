
fun main() {

    val imie = "Jan Golebiowski"
    val klasa = "4TI"
    val kierunek = "Technik informatyk"

    println("===== DANE UCZNIA =====")
    println("Imię i nazwisko: $imie")
    println("Klasa: $klasa")
    println("Kierunek kształcenia: $kierunek")

    fun obliczGodziny(godzinyTygodniowo: Int, liczbaTygodni: Int): Int {
        return godzinyTygodniowo * liczbaTygodni
    }

    val wynik1 = obliczGodziny(30, 10)
    val wynik2 = obliczGodziny(35, 15)

    println("\n===== WYNIKI OBLICZEŃ =====")
    println("Zestaw 1: $wynik1 godzin")
    println("Zestaw 2: $wynik2 godzin")
}
