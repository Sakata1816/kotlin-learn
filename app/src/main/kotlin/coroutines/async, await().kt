package coroutines
import kotlinx.coroutines.*

fun main()= runBlocking {
   val one=async {
        for(i in 0..5){
            println("fst fun is called $i's time")
            delay(500L)
        }
//       val a= launch {
//            for(i in 0..5){
//                print("$i\t")
//                delay(400L)
//            }
//        }

    }
    val two=async {
        for(i in 0..5){
            println("scnd fun is called $i's time")
            delay(500L)
        }
        12
    }
    one.await()
    val e=two.await()
    println(e)

   // check()

}


fun check()= runBlocking {
    val one=launch {
        for (i in 0..5) {
            println("1 fun is called $i's time")
            delay(500L )
        }
        hello()

    }
    val two=launch {
        for(i in 0..5){
            println("2 fun is called $i's time")
            delay(500L)
        }
        }
//    one.join()
//    two.join()
}
fun hello(){
    println("hello")
}
