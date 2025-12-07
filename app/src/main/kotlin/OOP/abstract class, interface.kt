package org.example.app.OOP

// abstract class name()constructor's params){body(everything}
// abstract class - это то же самое что и класс родитель(open class) только его нельзя использовать(вызывать)
//абстрактный класс жто всего лишь шаблон для наследования  другими классами
// абсолютно ничем не отличается от обычной фвункции, все в нем точно такое же как в обычной функции, только это шаблон для других функций

//astract class всегда по умолчанию типа open

abstract class Human1( val race:String,val age:Int,val pieceOfLiving:String,val address:String){
    constructor(race: String,age:Int):this(race,age,"ad0","qwert")
    var name:String=""
    //это ошибка из за неправильного использования конструктора,при одинаковом количестве параметров с одинаковыми расположениями типов данных
    //котлин не понимает у какого конутруктора брать данные и выдает ошибку(надо поменять переменные местами ,чтобы не совпадало с наследуюмым конструктором)

//    constructor(race:String,age:Int,name:String, address:String):this(race=race,age,"qwe00",address=address){
//      this.name=name
//
//    }

    open  fun getInfo(){
        println("his race is $race\nage is $age\n address is $ address")
    }
    init{counter++
    }
    companion object{
        var counter:Int=0
    }

    //так же можно создавать абстрактные методы
    //абстрактным методам нельзя давать тела, только нгазвание и параметр(тоже шаблон для изменения по нуждам)
    abstract val b:String
    abstract fun cout(a:Int)
}
// при наследовании у родителя(абстрактный класс) другой абстрактный класс не обязан реализоватьь абстрактные методы родителя
//но может реализовать абстрактные методы,создавать такие же методы но не
abstract class SecondAbs():Human1("Europioid",18,"Mars","baker's street"){
    fun cout(){
        println("2nd abs visited")
    }
}
class Check4End(): SecondAbs(){

    override fun  cout(a:Int){
        println("fun $a abs class")
    }
    override val b: String="name"
}


//вот тут пример двойного наследования
class SecondTry( name:String,age:Int, race:String,address:String): Human1(race,age,"Earth",address),Name{
    override fun getInfo(){
        print("dadada")
    }

    override fun info(a:Int){
        println("u using interfaces fun which returns u ur value which is $a")
    }
override val a=1
    //абстрактные методы необходимо изменять
    override val b: String="qwer"
    override fun cout(qwe:Int){
        print(qwe)
    }
}





///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

// interface - это почти тот же абстрактный класс только без конструктора
// у interace нету конструктора, все методы в нем по умолчанию абстрактные
// interface namr{ body}
// interface - это шаблон класса который нельзя реализовать напрямую , он служит для наследвания другими классами
// interfce имеет возможность использоваться в много-родном наследовании( т.е наследовать у другого класса и у интерфейсва одновременно)

interface Name{
    fun info(){
        println("dada")
    }
    fun info(a:Int)
    val a:Int
    class Obs(val name:String,val age:Int){

    }

    // в inteface нельзя использовать блок iint{} и compain object{}
//    init{
//        counter++
//    }
//    compain object{
//        var counter:Int=0
//    }
}
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

class Ex():ClassCall("123",12,"123"){
    override fun over(){
        println("вы дали значение для private конструктора")
    }
}
fun main(){


    val a= Check4End()
    a.cout(1)
    a.cout()

    val b: Human1= Check4End()
    //  b.cout()    ошибка потому что я вызвал класс  Check4End() через класс Human()
    //как работает наследование,оно не копирует методы родителя в ребенка
    //просто вызывает родителя от имени ребенка,а в родителе нету такой функции без параметра
    b.cout(2)
}