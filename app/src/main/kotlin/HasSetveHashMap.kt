package org.example.app

fun main(){
    // set aynı elemandan 2 adet barındırmaz
    val a = setOf(1,2,3,3,4,5,5)  // tekrar eden sayıları almadı
    println(a)
    println(a.size)

   val b = hashSetOf(1,2,3,3,4,5,5)
    b.add(6)
    println(b)
    val c = setOf(3,4,5,6,7,8,9,10) // toplu sayı eklemek için liste yapıldı
    b.addAll(c)  // toplu liste .addAll ile eklendi
    println(b)

    println("---------------------------------")

    // Map değer ve anahtar ilişkisi vardır
    // burada keyword ve value tek olarak sayılır  size : 3
    val e = mapOf<String,Int>("Elma" to 5,"Armut" to 10,"Muz" to 100)
    println(e)
    println(e.size)

    println(e.entries) // içerde olan herşeyi verir köşeli parantez içinde
    println(e.keys) // sadece anahtar kelimeleri listede veriyor
    println(e.values) // sadece değerleri listede veriyor

    println("---------------------------------")

    val h = hashMapOf<Int, String>(4 to "Kare",5 to "Beşgen",6 to "Altıgen")
    h.put(8,"Sekizgen") // ekleme için burda (put) kelimesi olacak
    println(h)
    h.remove(5)
    println(h)
}