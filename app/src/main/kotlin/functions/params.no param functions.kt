package org.example.app.functions

//vararg - это типо параметра для переменной, если написать перед переменной то можно создатьб много переменных такого типа
fun exp(vararg s:Int){
    var sum=0
    for(i in s ){
        sum+=i
    }
    println(sum)
}



fun main(){

    IntReturn(12)






    val ex:(Int,Int)->Int
    exp(1,2,3,4,5,6,7,8,9,0,12)

//anonim()
    // val parFun:(Int,Int,String)->Int - это функция в виде параметра, обычная функция с параметром, только пустая без тела

    //лямбда функции - это то же самое что и анонимная фнукция ,только с другим оформлением
   // {переменные,переменная -> тело функции}
    //по умолчанию в теле функции это return
for(i in 0..10){
    for(j in 0..12){
        if(j==1)   {
            println("j=1")
            //return
        }

    }
}
    println("exit")
val a:(Int,Int)->Int={a,b->a+b}
    val b=a(1,2)
val  e={a:Int,b:Int,c:Int->
    val name:String
    val finc=fun (place:String){
        println(place)
    }
    finc("Angren")
a+b+c
}
    val couat=e(1,2,3)
    println(couat)


    val Oleg:(String,Int,String,Boolean)->String= {name,age,place,job->
        println("true")
        name
    }
    println(Oleg("Oleg",32,"Tash",true))

//  val ch=ma(12)
//    println(ch)



    //к переменной prisReturn присваивается возвращаемое значение(return) от функции sum()
    // не присваивается статитчное значение функции к переменной, а только то что возвразает функция
    val prisReturn=sum(2,3)
}







//перегрузка функции, можно создавать много функци с одинаковым именем , но параметры должны быть разные
//
fun ma(a:Int=0)=a


fun hello(){
    println("hello world")
}
fun hello( a:Int, b:Int)=a+b

fun hello( a:Double, b:Int):Double{
    return a+b
}

fun hello(name:String)=name
//

//constant
const val name="Jaxongir"

//анонимная функция ничем не отличается от обычной функции , только у нее нету имени и придется ее присвоить переменной или функции в виде параметра
val anonim=fun ():Int{
    val a= readln().toInt()
    if(a>0)return a
    else println("a is not valid")
    return 0
}

//это однострочная функция и она автоматически понимает что надо возвращатьring
fun hel(name:String)=name
//анало   fun hello(name:String):String{ return name}

//обычно все функции типа void()-т.е пустые, ничего не возвращают
//fun add():Unit{} - невозвратная функция

//fun add():Int/String/Double/Float/Boolean{} - все виды возвразаемых значений

//fun name(name:String,age:Int){} - это параметрическая функция


//это то что возвращает функция после параметров если указать :Int/Char/String/Long/Double/Booleean
fun StringReturm(name:String):String{
    return name
}
fun CharReturm(symbol:Char):Char{
    return symbol
}
fun IntReturn(age:Int):Int{
    return age
}
fun VoidReturn(any:Any){
    println(any)
}
fun VoidReturn2(any:Any):Unit{
    println(any)
}
fun BoolRetur(alive:Boolean):Boolean{
    return alive
}

//ну то есть эта функция возвращает другую функцию у которого в ппараметрах два инта и которая возвразщает инт
fun FunReturn(coice:Int):(Int,Int)->Int{
    return ::sum
}

