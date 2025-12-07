package org.example.app.functions


//В Kotlin (и других языках) замыкание — это функция, которая:
//
//Может быть создана "на лету" (анонимная или лямбда).
//
//Запоминает окружение, в котором она была создана (локальные переменные).
//
//Может использовать эти переменные даже после выхода из области видимости.
//
//⚡ То есть замыкание = функция + данные, которые она захватила.

var counter=0
fun once(action:()->Unit):()->Unit{

    counter++
    println(counter)
 return action
}




fun main(){

    val helloOnce=once({ println("hello") })
    val hehe=once({ println("hello") })
    val haha=once({ println("hello") })





   // var counter = 0

//    val increment = {
//        counter++   // лямбда захватывает переменную counter
//        counter
//    }
//
//    println(increment()) // 1
//    println(increment()) // 2
//    println(increment()) // 3
    //т.е заапоминает сколько раз его вызвали /при каждом вызове коунтер увеличивается



//    val check= outer()
// println(check())
//    println(check())
//    println(check())
//    println(check())



//val a= readln().toInt()
//    val b= readln().toInt()
//    val m= multopay(a)
//    println(m(b))
//    println(multopay(a)(b))

//val s2=sum1()





//val s2=sum(3,4)
//    println(s2)
//    val s1=::sum1
//   println( s1()(1,2))
//println(sum1()(2,3))



//    val a= maсeCounter()
//    val b= maсeCounter()
//    println(a())
//    println(a())
//    println(a())
//    println(b())
//    println(b())
//    println(b())
//
//
//
//
//
//    val c= makeAdder(5)
//    println(c(2))
//    println(c(7))
//
// outer()()
//    outer()()
//    outer()()

}

fun outer():()->Int{
println("da")
    var counter=0
//    val ex= readln().toInt()
//    if(ex>0) println("u a right")
//    else println("u a also right")
    fun inner():Int{
        counter++

        return counter
    }


    return ::inner
    }


fun sum1():Int{
    println("1")
    return 1
}

fun multopay(n:Int):(Int)->Int{
    return {m:Int->n*m}
}

//анонимная функция и лямбда функции

fun maсeCounter():()->Int{
    var counter=0
    val a=fun():Int{
        counter++
        return counter
    }
    return a
}

fun makeAdder(x:Int):(y:Int)->Int={y->x+y}
fun ex():()->()->()->()->()->Int{
    return {{{{{1}}}}}
}

