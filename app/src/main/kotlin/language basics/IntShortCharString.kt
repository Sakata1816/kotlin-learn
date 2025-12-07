package org.example.app.`before OOP`

fun main(){
    //целочисленные типы данных но у них разный объем памяти(1,2,4,8)  и разные диапазоны от меньшего к большему
    val byte:Byte=1
    val short:Short=2
    val int:Int=4
    val long:Long=8


    //вещественные(дроби) типы данных
    //float пишется число в конце которого f
    //double тот же float только более точное и без быквы f
    val float:Float=1.1f
    val double:Double=1.0

    //Char - символьное значени пишется внутри одинарных ковычек 'n'(один символ)
    val char:Char='a'

    //String - это массив символов , строка из любых символов внутри двойных ковычек "text"
    val string:String="hello@123&"

    //Any - это любой тип данных
    val any:Any='a'


    //Boolean - это логический тип данных у которого всего два значения true/false
    val boolean:Boolean=true


    //а можно вообще не указывать и дать значение , язык сам присвоит ей тип данных в зависимости от параметра
    val name="Jahongir"


    //над чарами не работает арифметика
//    val g:Char='g'
//    val h='h'
//    println(g+h)

}