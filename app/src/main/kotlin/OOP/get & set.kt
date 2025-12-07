package org.example.app.OOP





//getter → отвечает за то, что будет возвращаться при чтении свойства.
//
//setter → отвечает за то, что будет происходить при изменении свойства (только у var, у val сеттера нет).

private class GetAndSet(){
    val n=12
    var age:Int=0
        // field = это значение в поле(по умолчанию), значение переменной кк=оторое выдается при вызове
        get()=field
        set(value){
            if (value <=100 && value>0){
                field=value
            }

        }
}






//examples
private class Persong{
    var age:Int=0
    get()=0
        set(value){
            if(value !in 0..120){
               field!=value
            }
        }
}
private class Rectangle{
    var width:Int=0
        set(value){
            if(value in 0..9999999){
                field=value
            }
        }
    var height=0
        set(value){
            if(value in 0..9999999){
                field=value
            }
        }
    var Rec:Int=0
        get()=width*height

}


private class Temperature(val celsius:Double){
    val fahrenheit:Double
        get()=celsius*(9/5)+32
    val kelvin:Double
        get()=celsius+273.15
}



private class BankAccount{
    var balance:Int=0
        set(v){
            if(v in 0..99999999999){
                field=v
            }
            else{field=0}
        }
    val isRich:Boolean
        get()=balance>=1000000


}


private class User(){
    var password:String=""
        get()="*".repeat(field.length)
        set(v){
            if(v.length>=6){
                field=v
            }
        }
}

fun main(){
    val e=Rectangle()
    e.width=-12
    e.height=10
    println(e.Rec)


//val a=GetAndSet()
//  a.age=12
//    println(a.age)

    val b:Persong=Persong()
    b.age=12
    println(b.age)


}