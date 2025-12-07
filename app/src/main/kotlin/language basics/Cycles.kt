package org.example.app.`before OOP`

import kotlin.math.max

fun main(){
    val a= readln().toInt()

    //for(условие){тело} - это цикл который и спользуется обычно при четких данных
    // цуклы нужны для того чтобы выполнить тело столько раз,сколько дано по условию

//    for( i in n..n1 step 2){
//        println("$i is i")
//    }
 //где "i" это переменная самого цекла / n..n1 - это диапазон цикла, т.е от "n" до "n1"/ step - это шаг изменения, т.е итерация будет выполняться через какой то ша(по умолчанию он равен одному и не обязательно писать)г
//../until/dowmTo
    for(i in 0..a step 2){
        println("i is $i")
    }

    for(i in 0..a){
        for(i in 0..a){
            print(".\t")
        }
        println()
    }



    //while - это тот же цккл но с неного другим оформлением и шаг изменения п ишется внутри тела цикла
    //while(условие){тело+ шаг}
    //если условие не верное то цикл не выполнится ,если условие верное но не указан шаг, то цикл будет бесконечным

    var b= readln().toInt()
    while(b<a){
        println("b еще не равен a")
        b++
    }

var c=0
    while(b<=a){
        while(c<=a){
        print("da")
        c++
        }
        println()
        c=0
        b++
    }


println()
    ///////////////////////////
    //do while - ничем не отличется от while, кроме , у него произойдет одна гарантированная итерация даже при неверном условии
    //do{тело+шаг}while(уловие)
    var ex=0
//    do{
//        println("example is good")
//ex++
//    }while (ex<a)
//

    var e=0
    do{
        do{
           print(".\t")
            ex++
        }while(ex<a)
        println()
        ex=0
        e++
    }while (e<a)



    //foreach{тело}
    //forEach() - это функция которая используется для параметра или чего то еще для исползования цикплы,при использовании параметр цикла по умолчанию "it"
    //forEach - по умолчанию берет с 0 левого индекса внутри списка и шаг всегда 1
    var sum=0
    val list= listOf(1,2,34,5)
    var max=list[0]

    list.forEach{
       // if(it>0) {println(it)}
//        println("${it}\t" +
//                "index=${list.indexOf(it)}")
      //  sum+=it
if(it>max) {
    max = it

}
    }
    println(max)

   // println(sum)


}

//continie - пропускает итерацию(или еще что то)
// break - выходит из цикла
//return - останавливает всю функуию
