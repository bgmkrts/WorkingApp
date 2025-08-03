package com.begumkaratas.uygulama

class Calisanlar(val isim: String, maas: Int, val departman: String, val yas: Int) {//1-2.soru
  //5.soru     private val _maas = maas
    private val _maas = maas

    fun maasGoster() {
        println(this._maas)

    }

}