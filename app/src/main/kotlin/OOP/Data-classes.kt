package org.example.app.OOP

open class Pers(val name:String,val place:String,val year:Int){
    fun inf(){
        println("name is $name\r year is $year\t place is $place")
    }
}


//data class - это просто класс с данными
//data-class - не может быть родителем
data class Person4This(val name:String,
                       val age:Int,
                       val place:String,
                       val color:String,
                       val  height:Double,
                       val hair:String){
    fun info(){
        println("adaf")
    }
init{
    println('d')
}
    constructor(name:String,age:Int):this(name,age,"asd","asd",98.0,"asdf")
}
// у дата-класса так же могут быть конструкторы, переменные,функции


////////////////////////////////////////////////////////////////////////
// это пример неправильного дата-класса, у дата класса всегда должен быть первичный конструтор
//data class Person4This2{
//    var color:String=""
//    var  height:Double=0.0
//    var hair:String=""
//}

//а у обычному классу не обязателен первичный конструктор
class Skuf{
    var name:String=""
    var age:Int=0
    var place:String=""
}


////////////////////////////////////////////////////////////////////////
//у дата класса всегда переменные должны быть другого имени нежели у класса родителя
// из за конфликта имен
data class Person4This3( val _name:String,val  _year:Int):Pers(_name,"Tash",_year){
    var place1:String=""
    var hairS:String=""
}
////////////////////////////////////////////////////////////////////////


fun main(){
    val a=Person4This3("jaxa",18)
    a.place1="tash"
    val b=Person4This3("jaxa",18)
  //  println(b.place)
    // компилятор сравнивает 2 реализации класса только по первичному конструктору
    //параметры внутри класса не учитываются при сравнении
    //println(a==b)


    val c=Person4This3("jaxa",18)
    println(c._name)
    println(c.name)
}