package org.example.app.OOP

//////////////////////////////////////////////////////////////////////////////////////////////////////////////
//про сам конструкор
//constructor(params){
// body:
// if,else,whe;
// dor,while,do while;
// fun/anonim fun/{};
// Int,Char,String,Double,Float;
// }
//////////////////////////////////////////////////////////////////////////////////////////////////////////////




// МОДУЛЬ 1
//ВТОРИЧНЫЙ КОНСТРУКТОР

//////////////////////////////////////////////////////////////////////////////////////////////////////////////
// Вторичный конструктор
//во втором конуструкторе все параметры проставливаются явно,то есть создаются параметры в классе и к ним присваиваюьтся параметры конструктора
class Country{

    var name:String=""
    var year:Int=0
    var location:String=""
    constructor(_name:String,_year:Int,_location:String){
        name=_name
        year=_year
        location=_location
    }

}
//тот же самый класс, только имя переменной в классе и в параметре конструктора одинаковые и присваивается через указатель, то есть котлин сам явно указывает чьяэ то переменная(класса)
class Country1{
    var name:String=""
    var year:Int=0
    var location:String=""
    constructor(name:String,year:Int,location:String){
        this.name=name
        this.year=year
        this.location=location
    }
}
//////////////////////////////////////////////////////////////////////////////////////////////////////////////



//МОДУЛЬ 3
// наследование конструктора с помощью :this()
///////////////////////////////////////////////////////////////////////////////////////////////////////////////
// как работает наследование конструктора через this(). При использовании this(), это то есть уже какой то существующий конструктор которая определится какой именно конструктор после присвоеня параметров
//параметры к классу можно присвоить явно и автоматически

class Person(val name:String,val age:Int,val place:String){
    var _age:Int=0
    fun getInfo(){
        println("person name is $name\n age is $age\n place is $place\n")
    }
    //можно создавать корструкторы с одинаковыми типами данных но в разном порядке
constructor(place:String,name:String,age:Int):this(name,age,place){
    if(age>=0 && age<=100) println("da")
}

    //нельзя создавать конструкторы с одмнаковыми типами данных и в одинаковом порядке
//    constructor(HomeName:String,YearOfOwn:Int,City:String):this(HomeName,YearOfOwn,City){
//        println("asf ")
//    }
    constructor(name:String,age:Int):this(name,age,"Angren"){
        if(age>=0 && age<=100)_age=age

    }
    constructor(name:String):this(name,18)

    //init{} - это блок инициализации, то-есть то место где выполняется код сразу при использовании класса
init{
    _age=31
    println(_age)
}
}


//МОДУЛЬ 2
//ПЕРВИЧНЫЙ КОНСТРУКТОР
//////////////////////////////////////////////////////////////////////////////////////////////////////////////

//есть два типа конструктора: первичный и вторичный конструкторы
//первичный конструктор - это конструктор который создается сразу при создании класса, ex; class Name(constructor params){body}

//////////////////////////////////////////////////////////////////////////////////////////////////////////////
//конструктор своими словами - это что то типа функции где ты указываешь параметры сразу при присовении класса
//обычный первичный конструктор
class PersTime(_time:Int,_period:Float){
    var period:Float=_period
    var time:Int=_time
    fun info(){
        println("time is $time\t period is $period")
    }
}
//это один и тот же класс только с разны испольнением
//если перед переменной в первичном классе написал val/var то оно автоматически проставливает переменные в классе
//первичный конструктор в хорошем виде
class PersTimeBetter( val time:Int,val period:Float){
    fun info(){
        println("time is $time\t period is $period")
    }
}
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//так выглядит первичный конструктор в полном виде
private class P constructor(val name:String){
}
//он равноценен
private class P1(val name:String){}




/////////////////////////////////////////////////////////////////////////////////////////////////////////////////

class Car(val engName:String, val year:Int,val brand:String,val model:String){
    fun getInfo(){
        println("engName=$engName\nyear=$year\nbrand=$brand\nmodel=$model")
    }
    var owner:Int=0
    constructor(engName:String,year:Int):this(engName,year,"GM","Chevy")
    constructor(engName:String,year:Int,brand:String, owner:Int ):this(engName,year,brand,"Ford"){
    }

}


fun main(){

    //вызывается именно тот конструктор к которому обратились
    //если они немного отличаются по типам данных то котлин сам поймет автоматически к какому конструктору обращаться
    val a2=Person("home","Jaxa",12)


    val a=Person("Shax",1991,"German")
    a.getInfo()
//val a=Person("jaxa",18)

    val b=Car("V12",1999,"porsche",2)
b.getInfo()
   println(b.owner)

    val c=Country("Switzerland",1765,"europe")
    c.name
}