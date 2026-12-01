package org.example.app

data class Student(val name: String, val surname: String, val number: Int, var point: Int? = null)

val students = mutableListOf<Student>()

fun main() {
    println("ÖĞRENCİ SİSTEMİ")
    menu()
}

fun menu() {
    print(
        """
        ------------------------
        [1] Yeni kayıt
        [2] Öğrenci sorgulama 
        [3] Öğrenci Puan girişi
        [4] Çıkış
        ------------------------
        işlem seçiniz:
    """.trimIndent()
    )
    val secim = readln().trim().toIntOrNull()

    when (secim) {
        1 -> yenikayit()
        2 -> ogrencisorgu()
        3 -> ogpuan()
        4 -> cikis()
        else -> {
            println("Hatalı giriş!!")
            menu()
        }
    }
}

fun yenikayit() {
    if (students.size >= 3) {
        println("Kayıt kapasitesi doldu!")
        menu()
        return
    }
    print("Öğrenci adı giriniz:")
    val ogadi = readln().trim()
    print("Öğrenci soyadı giriniz:")
    val soyadi = readln().trim()
    print("Öğrenci numarası giriniz:")
    val ognumara = readln().trim().toIntOrNull()
    if (ognumara == null) {
        println("sayı giriniz!!")
        menu()
        return
    }

    val student = Student(
        name = ogadi, surname = soyadi, number = ognumara
    )

    students.add(student)

    println("Öğrenci kayıt edildi.")
    menu()
}

fun ogrencisorgu() {
    println("Öğrenci no giriniz")
    val sorgu = readln().trim().toIntOrNull()
    if (sorgu == null) {
        println("sayı giriniz")
        menu()
        return
    }

    students.find { it.number == sorgu }?.let { student ->
        println(
            """
            Öğrencinin
            Adı: ${student.name}
            Soyadı: ${student.surname}
            Numaras: ${student.number}
            Puanı: ${student.point ?: "Girilmedi!!"}
            """.trimIndent()
        )
    } ?: println("Öğrenci bulunamadı!")
    menu()
}

fun ogpuan() {

    print("Puan girişi için öğrenci no giriniz:")
    val sorgu = readln().trim().toIntOrNull()

    if (sorgu == null) {
        println("Sayı giriniz!!")
        menu()
        return
    }

    val student = students.find { it.number == sorgu }
    if (student == null) {
        println("Öğrenci bulunamadı!")
        menu()
        return
    }

    println(
        """
            Öğrencinin
            Adı: ${student.name}
            Soyadı: ${student.surname}
            Numaras: ${student.number}
            Puanı: ${student.point ?: "Girilmedi"}
            """.trimIndent()
    )

    student.point?.let { point ->
        println("Bu öğrencinin puanı zaten girilmiş: $point")
        return
    }

    print("Öğrencinin aldığı puan: ")
    val puan = readln().trim().toIntOrNull()
    if (puan == null || puan !in 0..100) {
        println("0-100 arasında puan giriniz")
        return
    }

    student.point = puan
    println("Puan kayıt edildi!")
    menu()
}

fun cikis() {
    println("Çıkış yapılıyor !!!")
}

