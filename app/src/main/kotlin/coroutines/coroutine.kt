package coroutines

import kotlinx.coroutines.*
import org.example.app.functions.returnFun
import kotlin.system.measureTimeMillis
import kotlin.time.measureTime

//тут про:
//launch{}
//suspend fun()
//coroutineScope{}
//runBlocking{}
//launch{}.join()




// fun main() = runBlocking {
//    launch {
//        delay(1000L)
//        println("World!")
//    }
//    println("Hello,")
//}


//1. Что такое suspend?
//
//suspend — это модификатор функции, который говорит компилятору:
//
//«Эта функция может быть приостановлена и продолжена позже без блокировки потока».
//
//То есть обычная функция работает так:
//
//вызвал → она начала работать → она блокирует поток → закончила.
//
//А suspend-функция:
//
//вызвал → она может на каком-то месте сказать: «Ок, я остановлюсь» → поток освободился → потом продолжила с того же места.

//by metanit
//Модификатор suspend определяет функцию, которая может приостановить свое выполнение и возобновить его через некоторый период времени.

//что я тут сделал
// тут я просто сделал цикл с задержкой, блягодаря. функции delay(time), итерация замораживается на время

suspend fun cycle(){
    for(i in 0..5){
        for(j in 0..5){
            println("j is $j\t")
            delay(1000L)
            info()
        }
        println("first cycle is called")
        delay(500L)
    }
    println("u used async")
}

////////////////////////////////////////////////////
//🔹 Что такое coroutineScope
//
//Это suspend-функция из библиотеки kotlinx.coroutines.
//
//Она создаёт область (scope), в которой можно запускать корутины (launch, async).
//
//Главное свойство:
//👉 coroutineScope не завершится, пока все корутины, созданные внутри, не закончат работу.
//coroutineScope{} - это по сути лямбда функции(готовая) , внутр которой можно написать свои методы и вызывать готовые методы

//by metanit
//Корутина может выполняться только в определенной области корутины (coroutine scope). Область корутин представляет пространство, в рамках которого действуют корутины, она имеет определенный жизненный цикл и сама управляет жизненным циклом создаваемых внутри нее корутин.
//


//И для создания области корутин в Kotlin может использоваться ряд функций,
// которые создают объект интерфейса CoroutineScope.
// Одной из функций является coroutineScope. Она может применяться к любой функции,


suspend fun Cycle()= coroutineScope {
    for(i in 0..5){
        // launch{} - это лямбда функции которая запкускается и не дожидаясь выполнения идет дальше
        launch {

            delay(5000L)
            println("i is $i")

        }
    }
    for(i in 0..5){
        launch {
            delay(4700L)
            println("second cycle is called")

        }.join() //join()- это функция которая останавливает функция launch{} от выхода и заставляет выполнить свои свойства до конца ,а потом выйти
    }

}




suspend fun info() = coroutineScope {
    val job = launch(start = CoroutineStart.LAZY) {
        delay(200L)
        println("Coroutine has started")
    }
    //launch(start = CoroutineStart.LAZY)
    //то есть корутина не запустится пока не использовать функцию start()
    job.start()

}
/*
suspend fun main(){
    // cycle()
  //  Cycle()
    info()
}*/

//функция runBlocking блокирует поток и его можно возвращать в обычной функции
fun Hello()= runBlocking {
    repeat(10){
       val a= launch {
            delay(1500)
            println("u called launch from runBlocking(with join() fun) ${it+1}'s time")
        }

       /* launch {
            delay(1500)
            println("u called launch from runBlocking")
        }*/
        a.join()
    }


}

suspend fun Huiq(){
    val time= measureTimeMillis {
        val job=GlobalScope.launch{
            runBlocking{
                delay(1000)
                println("cs1")
                delay(1000)
                println("cs2")
                delay(1000)
                println("cs3")
            }

            coroutineScope {
                delay(1000)
                println("1cs1")
                delay(1000)
                println("1cs2")
                delay(1000)
                println("1cs3")
            }

        }
        delay(1200)
        println("cancelling")
        job.cancel()

    }
    println("time = $time")
}

fun qwet():()->Int={ ->
    println("wer")
1
}


suspend fun main() {
    Huiq()

    //////////////////////////////////////////////////////
/*val a= qwet()
    val b=a()
    println(b)*/
    //////////////////////////////////////////////////////

    //val b= Hello()

}