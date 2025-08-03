package com.begumkaratas.uygulama

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
//3.soru
        val begum = Calisanlar("Begüm", 20000, "yazılım", 29)
        val tuba = Calisanlar("Tuba", 25000, "hemsire", 23)
        val busra = Calisanlar("Busra", 15000, "bilgisayar", 27)
        val sevgi = Calisanlar("sevgi", 78000, "yazılım", 35)
        val merve = Calisanlar("merve", 45000, "öğretmen", 34)
        val songul = Calisanlar("songül", 38000, "bilgisayar", 35)
        val nilay = Calisanlar("nilay", 40000, "akademisyen", 37)
        val remzi = Calisanlar("remzi", 70000, "kaymakam", 28)
        val mehmet = Calisanlar("mehmet", 53000, "subay", 24)

        val calisanList =
            arrayListOf(begum, tuba, busra, sevgi, merve, songul, nilay, remzi, mehmet)
        calisanList.forEach {
            println(it.isim)
        }

        //4.soru  println(begum.maas) çalışmasın diye calisanlar classında valı kaldırdık._maas ekledik
                  begum.maasGoster()

        val yedinciSoru = calisanList.filter { it.yas < 25 }.map { it.isim }
        yedinciSoru.forEach {
            println(it)
        }

        val altinciSoru = calisanList.filter { it.yas > 30 }.filter { it.departman == "yazılım" }
            .map { it.maasGoster() }
        altinciSoru.forEach {
            it
        }
    }
}