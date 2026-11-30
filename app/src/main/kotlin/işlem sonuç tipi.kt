package org.example.app

fun main () {

    val number1 = 2147483647
    val number2 = 2147483647

    val sonuc  = (number1.toLong()* number2)

    // burada işlem sonuc tipinin işlemden önce belirlemeliyiz

    println("$sonuc")
}