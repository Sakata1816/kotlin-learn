package org.example.app.functions

//как рабоает логика
//она на самом деле возвращает не функцию,а возвразает то что возвращает функция
//например return factorila(n-1) возвразает не функция ,а то что возвращает функция fctorial()



fun factorial(n:Int):Int{

    counter++
    println(counter)
    return if(n==0)1
    else n* factorial(n-1)
}

//fun secFactorial(alf:String):String{
//    if(alf[-1]=="z")return "z"
//    else alf+" "+ secFactorial(alf++)
//}

//как работает рекурсия
//по теории функция возвращает сама себя
//но в этом случае в первую очеред она возвращает аргумент 'n' ,а уже
fun factPlus(n:Int):Int{
    return if(n==0) 0
    else factPlus(n-1)
}

fun factorMinus(n:Float, counter:Int=0):Float{
    val x= readln().toInt()
    return if (n<1) 0f
    else { n+ factorMinus(n/x,counter+1)
    }
}



fun main(){
    val hah= factorMinus(16f)
    hah



//    val che= factPlus(5)
//    println(che)

    //тут мы создаои строку string="afsg" , содали переменную ch и присвоили символ изз строки string
    // тем самым переменная ch стала типа char и ее можно менять(инкремент/дикремент)
   var string="adsg"
var ch=string[0]
    println(ch++)


    val a= factorial(5)
    println(a)
    var b:Char='a'
    b++
    println(b)

}