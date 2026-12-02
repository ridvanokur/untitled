package org.example.app

fun main() {

    var sayi = 1
    while (sayi <= 10) {
        println(sayi)
        sayi++
    }

    val ramdomList = arrayListOf<Int>()
    var sayac = 0

    while (sayac <= 20) {
        val randomSayi = (1..100).random()
        ramdomList.add(randomSayi)
        sayac++
    }
    println(ramdomList)

    var i = 4
    // do while da sart saglanmasada sadece do bir kere çalışır
    do {
        println("sayi $i")
        i++
    } while (i < 10)

}