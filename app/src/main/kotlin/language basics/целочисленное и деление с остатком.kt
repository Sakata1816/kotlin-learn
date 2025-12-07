package org.example.app.`before OOP`

fun main(){
    val a=31
    val b=16
    if(a%2==0)
        println("a четное")
    else println("a не четное")

    for(i in 0..a){
        if(i%2==1) continue

        println(i)
    }
    // % остаток от деления
    // / деление на цело без остатка(будет показывать ответ от деления)


    val n=21
    println(n/3)

    val s=15
    val s2=16.1
    println(s+s2)

    val s3=s*s2
    println(s3)
    println(s2/s)
    println(n/s)

}