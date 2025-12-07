package org.example.app.OOP

class Person21(var name:String,val age:Int,val place:String){
    fun getInfo(){
        println("name is $name\tage is $age\t place is $place")
    }
}

//у объекта нуте конструктора
object Pers1{
    var name: String=""
    var age:Int=0
    var place:String=""
}
fun main(){
    val a= Person("jxaa",18,"Angren")
    Person("jaxaa",18,"Angren").getInfo()
    val d=Person("dadada",11,"tshs")
    println(d.name)
    println(a.name)



    //object- это уже готовй объект класса
    //1 вариант
//    object Pers{
//        var name: String=""
//        var age:Int=0
//        var place:String=""
//    }
    //это одно и то же только при  разном испонении
    // 2 вариант
    //обычный объект класса
    //  val Pers= Person("",0,"")

//

//    val b = Pers
//    Pers.name="qwer"
//    println(b.name)
//b.name="qwe"
//    val c= Pers
//    c.name="shax"
//    println(c.name)
//
//    println(b.name)
//
//    println(Pers.name)

    //это АНОНИМНЫЙ ОБЪЕКТ
    //реализация такая же как у анонимного класса
    //к переменной присваивается объект по ссылке автоматически
    val exp1=object {
        var brand: String=""
        var year: Int=0
        var height: Double=0.0
        var weight: Double=0.0

        fun inf(){
            println("brand is $brand")
        }
    }
    //у объекта все переменнык статчиные и вне зависимости сколько есть объектов этого объекта,они все это один объект
    //то есть значение статичное для всех
    val exp2=exp1
    exp1.year=2006
    println(exp2.year)
    println("##########################################################################################")

    //
    val exp3=sec("Vlad",22,"none")
    print(exp3.name)
    val exp4=sec("Vlad1",22,"none")
    print(exp4.name)

////////////////////////////////////////////////////////////////////////////////////////////
    val f=createAnon()
    f.show()
    ////////////////////////////////////////////////////////////////////////////////////////////

    // создаем оюъект который наследует свойства у класса
    val tr=object:Pe("Abdulaziz"){
        override fun info() {
            println("hello, my name is $name, and i want to help u")
        }
    }

    hello(tr)

    val tra=Pe("Javlon")
    //наследование анонимных объектов
    val ti= object:Pe("Akmal"){
        var age:Int=0
        override fun info() {
            age=readln().toInt()
            println("your name is $name\n and ur age is $age")
        }
    }
    hello(ti)
    hello(tra)


}



//анонимный объект как возвращаемое значение

//модификаторы видимости для функций тоже существуют
//по умолчнию все функции типа public
// public fun - функция доступная всем во всем package
// private fun - функция доступная только в своем package
// функция может возвращать и объекты класса(экземпляр класса)банонимные объекты

//методы возвращаемого объекта будут работать только если функция типа private
private fun sec(_name:String,_age:Int,_secure: String)=object {
    var name:String=_name
    var age:Int=_age
    var secure=_secure
}
private fun createAnon() = object {
    val id = 42
    fun show() = println("id = $id")
}

//анонимный объект как аргумент функции
open class Pe(val name:String){
    open fun info(){
        println("ur name is $name")
    }
}

fun hello(persone:Pe){
    persone.info()
}