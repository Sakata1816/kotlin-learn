package org.example.app.OOP


//compain object
////compain object  - это можно сказать функция где хранятся общие данные класса вне зависимости
// это общее свойство класса , статично, не зависит от объектов класса


//companion-объект определяется внутри некоторого класса и позволяет определить свойства и методы, которые будут общими для всех объектов этого класса.

//init{} - это блок инициализации, то есть тот участок(тело функции) которая при вызове класса осузествляет написанный в ней код

class Per(val name:String){
    init{
        counter++

    }
    companion object{
        var counter=0

    }
    val c:Int
        get()= counter
}

//compain object  НЕ НАСЛЕДУЮТСЯ
open class Pesr(val name:String){
    init{counter++}
    companion object{
        private var counter=0
        fun getInf(){
            println(counter)
        }
    }

    //but u can use compain object inside this class with func's
    fun getInf1(){
        println(counter)
    }
}

class PesrChild(name:String):Pesr(name)

fun main(){
    val a=Per("jaxa")
    Per("jaxa")
    Per("jaxa")
    val b=Per("jaxa")
   println(Per.counter)
    //через объект класса нельзя образщаться к compain object
   // println(a.counter)

    //но внутри класса можно создать переменную и через геттер вызвать эту переменную
println(a.c)

    println("?????????????????")
    println()
    val c=Pesr("Tim")
    Pesr.getInf()
    c.getInf1()
    println()

    //нельзя обращаться к compain object через ребенка, только локальный объект для класса
    val d=PesrChild("Said")
    //PesrChild.getInf()


}