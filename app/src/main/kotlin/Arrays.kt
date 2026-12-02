package org.example.app

fun main(){

    val a = listOf<Any>("ali","veli",1,3,5,'a','b',true,false)
    println("$a\n")

    val b = arrayOf(1,2,3)
    println(b[1])

    println("----------------------------------------------")
    val c = arrayListOf< Int>(1,2,3,4,5,6,7,8,9,10)
    c.add(11)
    println(c)
    c.remove(5)
    println(c)

    val d = mutableListOf(1.0,2.0,3.0)
    println(d)
    println(d.add(4.0))
    println(d)

    println("----------------------------------------------")
    val e = mutableListOf(1,2,3,4,5,5,5)
    println(e.size)     // burda kaç tane eleman var
    e.add(9)        // en sona eleman ekle
    println(e)
    e.add(2,100) // belirli yere eleman ekle
    println(e)
    e.remove(5) // eleman çıkar
    println(e)
    e.addAll(listOf(10,20,30,40)) // toplu eleman ekleme
    println(e)

    println("----------------------------------------------")
    c.set(2,200) // seçilen eleman ile yer değiştirme
    println(c)
    println(e.contains(5)) // bu değer içinde var mı true false döner
    println(e.containsAll(listOf(4,5))) // birden çok değer içinde var mı true false döner

    println("----------------------------------------------")

    e.reverse()     // liste ters çevirme
    println(e)
    e.sort()          // liste küçükten büyüye sıralama
    println(e)
    e.clear()       // liste temizleme boş liste verir
    println(e)
}