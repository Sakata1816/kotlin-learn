package org.example.app.functions

import org.example.app.OOP.ClassCall

fun sum(a:Int,b:Int)=a+b
fun den(a:Int,b:Int)=a-b
fun mult(a:Int,b:Int)=a*b
fun dec(a:Int,b:Int)=a/b

//функция высокого параметра называется функция у которогт в параметрах есть другая функция
//в параметрах функции можно заполнить параметрической функцией

fun high(a:Int,b:Int, fin:(Int,Int)->Int){
   println(fin(a,b))
}
fun empty(a:Int,b:Int):Int{
    return 0
}

//функия высокого порядка где возвразается функция в виде ссылки
fun returnFun(key:Int):(Int,Int)->Int{
    when(key){
        1->return ::sum
        2->return ::den
        3->return ::mult
        4->return ::dec
        else->return ::empty
    }
}


fun main(){

    val a= readln().toInt()
    val b= readln().toInt()

    val xam=returnFun(1)
    println(xam(a,b))
//    try {
//        high(a, b, ::dec)
//    }
//    catch (e:Exception){
//println("ltktybt yf 0 ytkmpz")
//    }



    //если вызвать классс из другого пакета то ИДЕшка сама мпортирует ее к  файлу
    val qw: ClassCall = ClassCall("jaxa",18,"Angren")
    qw.over()



    //:: - это работает как ссылка к функции
   //йцуval name=::someFunName

    //присвоение переменной функцию с готьовыми параметрами
    val any=sum(1,2)
 //  println( any)


//присвоение пустой переменной саму функцию по сылку в следствии чего переменная станет функцией
    val any1=::sum
   // println( any1(a,b))

    //присвоение пустой функции в виде параметра обыной функции через ссылку
    val any2:(a:Int,b:Int)->Int=::den
  //  println(any2(2,1))

}


