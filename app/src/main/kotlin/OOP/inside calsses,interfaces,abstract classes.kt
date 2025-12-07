package org.example.app.OOP

import org.example.app.OOP.PersomFor.InsidePerson

private open class PersomFor(val name:String,val age:Int,val place:String){
    fun info(){
        println("u called fst class")
    }
  private class InsidePerson(val name:String,val age:Int){
        fun info(){
            println("u called scnd class")
        }
    }
    inner class Second(a:Int){
        fun info1(){
            println("qwe")
        }
    }
    //внутри класса я по сути могу создавать объекты этого класса , но я не могу его использовать снаружи(ни объект ,ни класс)
   // val arry = InsidePerson("Shax",18)


}

//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////


interface SomeInterface {
    class NestedClass
    interface NestedInterface
}
//создать объект класса внутри. интерфейса
private  fun checkForUse(){
    val a=SomeInterface.NestedClass()
}

class SomeClass {
    class NestedClass
    interface NestedInterface{
        val nameL:String
        fun info(){
            println("da")
        }
    }
}
class Child(val age:Int):SomeClass.NestedInterface{
    override val nameL:String="qwer"
    override fun info(){
        println("ur childs name is $nameL\t age is $age")
    }
}

///////////////////////////////////////////////////////////////////////////
//inner class
class ParentOut(var capital:Int){
    fun show(){
        println("ur capital is $capital")
    }
    inner class Child(){
        fun ogrizok(s:Int){
            capital-=s
            println("child is spendind $s every time u using \ncapital now is $capital")
        }
    }
    val name:String=":qwe"
}



fun main(){
//    val a=PersomFor.InsidePerson("Jakhongir",18)
//    a.info()

    //если вложенный класс типа private то создать его обхект вне его наружнего класса невозможно
    // и даже обекты этого класса нельзя вызвать
/*    val b=PersomFor.arry
    val c=PersomFor.InsidePerson("asd",12)*/

    //при создании объекта вложенного класса с атрибутом типа "Inner" конструктор внешнего класса необходимо заполнить
    val b=PersomFor("Jaxa",13,"angren").Second(12)

// inner class позволяет самому "классу" иметь доступ к методам внешнего класса
    // а  объект внутреннего класса не может вызвать ьметоды внешнего класса
    val a=ParentOut(2000).Child()
    a.ogrizok(1)
   // a.name



}