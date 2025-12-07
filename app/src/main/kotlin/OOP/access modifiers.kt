package org.example.app.OOP

// модфикаторы видимости
//если всего 3 вида - это public/private /protected

//by metanit
//private: классы, объекты, интерфейсы, а также функции и свойства, определенные вне класса, с этим модификатором видны только в том файле, в котором они определены. Члены класса с этим модификатором видны только в рамках своего класса


//private - тип который можно использовать только в своей обоасти видимости
//например если нв глобально области написать private class - то этот класс будет доступен только в своей package.kt
//в глобальной области можно писать и private fun()
//если private методы внутри класса, то эти методы будут доступны только фнутри этого класса
private class PrivateClass(){
protected var name:String=""
    protected fun cout(){
        println(name)
    }
    init{cout()}
}
private fun cout(){
    val name="qwr"
}




//by metanit
//protected: члены класса с этим модификатором видны в классе, в котором они определены, и в классах-наследниках

// prtotected - это модификатор который дает доступ только методам внутри класса и наследникам этого класса
//метод protected можно использовать только внутри класса/функции

class ProtectedClass(){
    protected fun couteInf(){
        println("вы вызвали protected fun")
    }

}


//by metanit
//public: классы, функции, свойства, объекты, интерфейсы с этим модификатором видны в любой части программы. (При этом если функции или классы с этим модификатором определены в другом пакете их все равно нужно импортировать)

// public - это модификатор для классов, функций, интерфейсов со свойстов видимости вне этого package.kt
//все мтоды по умолчания типа згидшс и писать ее необязательно
class N{
    val name:String=""
    var age:Int=0
    fun coutInfo(){
        println("name is $name\n age is $age")
    }
}
//это равноценные классы
public class N2{
    public val name:String=""
    public var age:Int=0
    public  fun coutInfo(){
        println("name is $name\n age is $age")
    }
}



//для конструкторов тоже действуют модификаторы видимости
// privete construcator - это конструктор к которому могут обращаться только методы внутри этого класса(другие конструкторы)
open class FstCourse private constructor(val name:String,val age:Int){
    var place:String=""

    // protected constructor - это конструктор к которому могут обращаться только методы внутри этого класса и наслденики
    protected constructor(name:String,age:Int,place:String):this(name,age){
        this.place=place
    }
    val a=FstCourse("shax",18)


}
open class ClassCall( name:String,age:Int, place:String):FstCourse(name,age,place){
  open  fun over(){
        println("вы дали значение для private конструктора")
    }
}


//чтобы использовать классы в других пакетах/модулях нужно их импортировать или вызывать через имя пакета.ClassName
//internal class - это классы которые видны только в своем модуле
// project -> app - это модуль
internal class NoCar(val name:String,val yearOfOwn:Int){
    internal fun inf(){
        println("body of internal fun in internal class")
    }
}
internal fun name(){
    println("bodu of internal fun")
}

fun main(){

    //это объект класса FirstCourse()
    //к объекту какого то класса можно вызвать через наследника этого класса, только в таком случае методы наследника будут недоступны родителю
    val b:FstCourse

    val a:ClassCall=ClassCall("jaxa",18,"Angren")
    a.over()



}


