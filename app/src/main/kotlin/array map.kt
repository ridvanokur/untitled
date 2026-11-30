package org.example.app

fun main() {

    val a = arrayOf(1,2,3,4,5)
    println(a[4])


    val b = HashMap<String, Int>()

    b.put("ali",15)
    b.put("veli",20)
    b["Deli"]=20

    println(b)

    val c = hashMapOf< Int, String>(34 to "istanbul", 16 to "bursa")

    println(c[16])

}