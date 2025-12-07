package org.example.app.`before OOP`

fun main(){
    //функция readln() это как cin>> в плюсах, для присвоения значения через консоль, по умолчанию присваивает значение типа string
    val name= readln()
    val age= readln().toInt()

    //функция println() нужня для вывода информации в консоль c последующей сменой строки
    //функция print() нужня для вывода информации в консоль

    println("hello wrold\n" +
            "name is $name\n" +
            "age is $age")

    println("age+age=${age+age} or 2 age = ${2* age}")
}