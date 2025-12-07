package coroutines
import kotlinx.coroutines.*

suspend fun plaace()=coroutineScope {
    var counter=0
    val job=launch {
        for (i in 0..10) {
            counter++
            println(counter)
            delay(1000L)
        }
    }
    job.join()

    async{
        launch {
            for(i in 0..5){
                println("hello")
                delay(500L)
            }

        }.join()
        launch {
            for(i in 0..5){
                println("hello sec")
                delay(500L)
            }
        }.join()
    }
}


//suspend fun main()=coroutineScope {
//    plaace().join()
//
//}

//как понял  runBlocking {} это функция типа CoroutineScope{}



// this is your first suspending function
suspend fun doWorld() {
    fun a()=runBlocking {
        launch{
            delay(1000L)
            println("World!")
        }
    }
    a()

}



//suspend fun() - это функция которая позволяет приостанавливать поток,в отличии от обычной функции
//suspend fun() могут вызвать дргуие suspend fun()
//suspend fun() - может вызывать оычные функции,а обычные функции не могут вызывать suspend fun()
//suspend fun() имеет встроенные функции типа delay()
suspend fun experience(){
    delay(100L)
    println("qwe")
    experiemce2()
}

fun experiemce2(){
    println("da")
}

///////
//////////////////////////////////////////////////////////////////////////////////////////////////
suspend fun parentCoroutine() {
    println("Before scope")

    coroutineScope { // ↓ Родительская корутина ПРИОСТАНАВЛИВАЕТСЯ здесь
        launch {
            delay(2000) // Делаем что-то долгое
            println("Child done")
        }
        // Поток ОСВОБОЖДАЕТСЯ для других корутин!
    } // ↑ Родительская корутина ВОЗОБНОВИТСЯ только когда все дети завершатся

    println("After scope") // Выполнится после всех
}
//////////////////////////////////////////////////////////////////////////////////////////////////













//////////////////////////////////////////////////////////////////////////////////////////////////
fun badExample() {
    runBlocking {
        launch {
            delay(2000) // Корутина 1 - поток заблокирован
            println("Done 1")
        }
        launch {
            delay(2500) // Корутина 2 - поток все еще заблокирован
            println("Done 2")
        }
        delay(550L)
        println("qwe")
    }
    // Общее время: ~5000ms (последовательно!)

}

suspend fun badExample1(){
    val a=coroutineScope {
        launch {
            delay(3000) // Корутина 1 - поток заблокирован
            println("Done corScope1")
        }
        launch {
            delay(5000) // Корутина 2 - поток все еще заблокирован
            println("Done corScope2")
        }
    }
    println("Pudge")

    val b=coroutineScope {
        launch {
            delay(3000) // Корутина 1 - поток заблокирован
            println("Done sec corScope1")
        }
        launch {
            delay(5000) // Корутина 2 - поток все еще заблокирован
            println("Done sec corScope2")
        }
    }
    val c=runBlocking {
        launch {
            delay(2000) // Корутина 1 - поток заблокирован
            println("Done 1")
        }
        launch {
            delay(2500) // Корутина 2 - поток все еще заблокирован
            println("Done 2")
        }
        delay(550L)
        println("qwe")
    }
    println("invoker")
}
//////////////////////////////////////////////////////////////////////////////////////////////////







//fun main() = runBlocking { // this: CoroutineScope
////    doWorld()
////    println("Hello")
//
//    badExample1()
//   // badExample()
//
//
//}


//как я понял
//разница между coroutineScope{} & runBlocking{}
//сoroutineScope{} - это функция которая работает только в функции типа suspend и она не приостанавливается поток пока выполняется,а работает параллельно с потоком
// ну то что выполнялось до coroutineScope{} продолжит выполняться параллельно с coroutineScope,а ие что дальше на время прекратятся


//runBlocking{} - это функция которая работает во всех видах функций ,ее главое отличие то что она останавливает поток пока не выполнит свои методы
//например выполняется какая то функция и доходит до runBlocking{}- то функция прекратится и начнется runBlocking{}

//fun main() = runBlocking {
//    // параллельная задача
//    launch {
//        repeat(10) {
//            delay(500)
//            println("tick $it")
//        }
//    }
//
//    // с coroutineScope
//    suspend fun withCoroutineScope() {
//        coroutineScope {
//            launch {
//                delay(2000)
//                println("Done coroutineScope")
//            }
//        }
//    }
//
// с runBlocking
//    fun withRunBlocking() {
//        runBlocking {
//            launch {
//                delay(2000)
//                println("Done runBlocking")
//            }
//            launch {
//                delay(2000)
//                println("Done runBlocking")
//            }
//
//        }
//    }
//
//
//    println("=== coroutineScope ===")
//    withCoroutineScope()   // тут "tick" будет печататься параллельно!
//
//    println("=== runBlocking ===")
//    withRunBlocking()      // тут "tick" остановится, пока не выполнится блок
//
//}


fun demoCoroutine()=runBlocking {
    repeat(10) {
        launch() {
            coroutineScope {
                println("start ${Thread.currentThread().name}")
                delay(500)
                println("end ${Thread.currentThread().name}")
            }

        }
    }
    repeat(10) {
        launch {
            runBlocking {
                delay(5000)
                println("$it's runBlock")
            }
        }
    }

}




fun main(){
    demoCoroutine()
} 

fun helloMy():()->Unit{
    val a:()->Unit=fun(){
        println("we")
    }
    return a
}

suspend fun hola()=coroutineScope {
    launch {

        delay(500L)
        println("qwe")
    }
}


// так нельзя
/*
suspend fun qwe(){
    launch{

    }
    async{

    }
}
*/

fun opemRun()=runBlocking {
    repeat(10){
        launch {
            delay(1000)
            println("launch")
        }
        async{
            delay(1000)
            println("async")
        }
    }
}

fun promice(){
    val a=runBlocking {
        repeat(10){
            val b=   async {
                delay(1000)
                println("promice that il back res")
            }
            /*println(b.await())*/

        }


    }

}

//suspend fun main(){
//    //val a=::promice
//    /*a()*/
//runBlocking{
//        repeat(10){
//          val a=  async {
//                delay(10000)
//              println("as")
//
//                "async"
//            }
//            println(a)
//
//        }
//
//    }
//



/*
val a=coroutineScope {
    launch {
        delay(550L)
        println("qwe")
    }
}
*/

/*opemRun()*/


//}

//чем отличается launch{} от async{}
//launch{} - это корутина которая выполняет параллельно с потоком
//launch{} не возвращает значение а просто запускает корутину и выходит
//ассоциация как дать задания в котором не нужен ответ
fun Again()=runBlocking {
    repeat(10){
        launch {
            delay(2500)
            println("u called launch throw")
        }.join()
        launch {
            delay(1500)
            println("u called second launch throw")
        }.join()
    }//функия join() позволяет launch{} дождаться пока выполнится корутина , а не просто выйти
}
//async{} - это корутина которая гарантированно дожидается своего результата
//async{} - корутина которая возвращает значени любого типа(даже unit), то есть функция которая не хакончится пока не вернет результат
//ассоциация как дать задание ожидая результат
fun again()=runBlocking {
    repeat(10){
        async {
            delay(2500)
            println("u called async throw")
        }.await()
        async {
            delay(1500)
            println("u called seond async throw")
        }.await()
    }//функция await() нужна для того чтобы не выходить из корутины пока не получит ответ
    //по умолчанию возвращает код на ответ ,а не сам ответ, а с фуункцией await() вернет именно тот ответ который в него заложен

}

fun again1() = runBlocking {
    val d1 = async {
        delay(1500)
        println("u called async throw")
        1
    }
    val d2 = async {
        delay(1500)
        println("u called second async throw")
        2
    }
    repeat(10){
        //тут я просто вызываю переменные к которым присвоил значения которые возвращают корутины
        println(d1.await())
        println(d2.await())
    }


    // функция .await() позволяет дождаться и полуичть ответ от корутины async{}
    // без функции awai()  вернется не ответ ,а ссылка на ответ
    /*  val sum = d1.await() + d2.await()
       println("Sum = $sum")*/
}
/*fun main()=runBlocking {
    again1()
}*/


