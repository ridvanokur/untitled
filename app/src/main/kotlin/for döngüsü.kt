package org.example.app

fun main() {

    val a = arrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)

    // burda her a dizesindeki itemlere tek tek ulaşıldı
    for (item in a) {
        println(item)
    }
    println("------------------------------")
    // burda boş bir mutable liste oluştu
    val b = arrayListOf<Int>()
    println(b)

    for (i in a) {
        b.add(i)
    }
    println(b)
    // burada range sayı aralıgı eklendi
    for (i in 11..15) {
        b.add(i)
    }
    println(b)

    // burada until son sayı hariç dahil edilmeden aralık alır
    for (i in 1 until 5) {
        b.remove(i)     // burada bu sayıları çıkarıldı
    }
    println(b)
}