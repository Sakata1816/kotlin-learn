package org.example.app.OOP



// делегирование своими словами
//делегирование это как передать часть обязанностей класса другому классу
// например класс наслдеует интерфейс и может использовать его методы, можно делегировать его методы жругому классу, то есть ппри создании объекта класса мы передаем(делегируем) объект интерфейса другому классу
// то есть другой класс может использовать только методы интерфейса которые унаследовал класс,а методы самого класса использовать не может

////////////?////////////?////////////?////////////?////////////?////////////?

// пример обычного делегирования
interface Messenger{
    fun info()
}
class MesNmae(val messenger:String):Messenger{
    override fun info(){
        println("ur messenger is $messenger")
    }
    var age:Int=12
}
class Delegate(val Users:Int,val m:Messenger):Messenger by m{
}
////////////?////////////?////////////?////////////?////////////?////////////?

interface Base{
    fun info()
}
class Mes(val name:String):Base{
    override fun info(){
        println("info")
    }
}

interface Base1{
    fun info1()
}
class Mes1(val name:String):Base1{
    override fun info1(){
        println("info1")
    }
}

// в обычных классах не могут быть абстрактыне методы
//class dadad(val name:String){
//    abstract fun info()
//}


///////////?////////////?////////////?////////////?////////////?////////////?
open class Messenger2{
     open fun info(){
         println("da")
     }
}
class MesNmae2(val messenger:String):Messenger2(){
    override fun info(){
        println("ur messenger is $messenger")
    }
    var age:Int=12
}

//делигирование работает только с интерфейсами
//делигровать классы нельзя
//class Delegate2(val Users:Int,val m:Messenger2):Messenger2() by m{
//}
///////////?////////////?////////////?////////////?////////////?////////////?

// можно использовать множественное делигирование, только если в наследуемых объектах интерфейса нету объектов с одинаковыми именами
class Del(val name:String,n:Base,m:Base1):Base by n,Base1 by m



///////////////////////////////////////////////////////////////////////////

// вид номер 1
class InstMes(progName:String):Messenger3{
    override val programName: String=progName

}
interface Messenger3{
    val programName: String
}
// вид номер 2
class InstantMessenger(override val programName: String) : Messenger3

class SmartPhone(val name: String, m: Messenger3) : Messenger3 by  m{
    override val programName = "Default Messenger"
}
///////////////////////////////////////////////////////////////////////////


fun main(){
    val Telegram=MesNmae("Telegram")
    val Users=Delegate(12,Telegram)




    ///////////////////////////////////////////////////////////////////////////
    val telegram = InstantMessenger("Telegram")
    val pixel = SmartPhone("Pixel 5", telegram)
    println(pixel.programName)  // Default Messenger
}

