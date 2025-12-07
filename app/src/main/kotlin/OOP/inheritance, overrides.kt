package org.example.app.OOP

open class Human(val race:String,val age:Int,val height:Double,val weight:Double){
    // open fun
    // open fun - это та же самая функия у родителя, но эту функция класс ребенок может изменить под себя
    open fun info(){
        println("humans params\n" +
                "race = $race\n" +
                "age = $age\n" +
                "height = $height\n" +
                "weight = $weight")
    }
    fun NotOpen(name:String){
        println(name)
    }

}

open class car{
    fun info(){
        println("car")
    }
}

//даже при наследовании класса без первичного конструктора , скобки писать обязательно
//в обычном случае множественное наследование запрещено
//только в интерфейсах можно
//class Exper(name:String):car(),Human("qwe",12,12.1,13.1)


class Person3(val name:String, age:Int,val color:String):Human("afroid",age,180.1,68.3){
    //при изменении функции родителя у ребенка, название функции и ее парампетры должны быть одинаковыми , только тело другое
// override - это параметр функции который хочешь изменить
    override fun info(){
        println("humans params\n" +
                "race = $race\n" +
                "age = $age\n" +
                "height = $height\n" +
                "weight = $weight\n" +
                "name = $name\n" +
                "color = $color")
    }
}

// если в конструкторе создавать элементы с val/var то они автоматическ присваиваются к методам внутри класса
class Person1(val name:String,age:Int,height:Double,weight:Double,cto:Int):Human("Europoid",age,height,weight){
    //а если без val/var в консутркторе , то придетсч вручную как ниже сделал
    val cto=cto

}


fun main(){
    val a=Person1("da",12,12.1,13.1,1)
    a.NotOpen(a.name)
    println(a.cto)
    a.info()

    val b=fun(a:Human){
        println(a)
    }
println()
    val c:Human=Person3("Sadam",21,"White")
    c.info()
}