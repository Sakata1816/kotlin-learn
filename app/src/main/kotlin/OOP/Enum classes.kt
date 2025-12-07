package org.example.app.OOP

//Enums или перечисления представляют тип данных, который позволяет определить набор логически связанных констант. Для определения перечисления применяются ключевые слова enum class. Например, определим перечисление:

//enum class в Kotlin — это перечисление фиксированного набора значений.
//Он нужен, когда у тебя есть ограниченный список вариантов, и других быть не должно.


//enum class name(not constructor,it's classes objects params){obgects,ex:monday(param),tuesday(param);}
//val a=name.object

//своми словами
//как я понял это класс в котором есть определенное количество значений

enum class Day {
              Monday,Tuesaday,Wednesday,Thursday,Friday,Saturday,Sunday
}
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
enum class Day1(val value:Int){
    Monday(1),Tuesaday(2),Wednesday(3),Thursday(4),Friday(5),Saturday(6),Sunday(7)
}
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

enum class Day2(val value:Int){
    Monday(1),Tuesaday(2),Wednesday(3),Thursday(4),Friday(5),Saturday(6),Sunday(7);

    fun info(a:Day2)=value-a.value
}

////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//name: возвращает название константы в виде строки
//
//ordinal: возвращает порядковый номер константы

//а еще тут порядок обязательно через запятыве и заканчивать обхекты перечисления с ";"
enum class Day4(val value: Int){
    MONDAY(1), TUESDAY(2), WEDNESDAY(3),
    THURSDAY(4), FRIDAY(5), SATURDAY(6),
    SUNDAY(7);
}
///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

enum class DayTime{
    Day{
        override val timeInAm: Int=12
        override val DayTime:String="After a dat"
        override fun info(){
            println("time in PM is $DayTime\n time in AM is $timeInAm")
        }
    },
    Night{
        override val timeInAm: Int=22
        override val DayTime:String="After a dat"
        override fun info(){
            println("time in PM is $DayTime\n time in AM is $timeInAm")
        }

    };

    abstract fun info()
    abstract val timeInAm:Int
    abstract  val DayTime:String
}

////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//так, тут мы создали просто енам класс с свойствами
//и создали функцию к которой катдается образ енам класса и параметры типа инт, и в зависимости какой тип класса указан в параетрах выполнится условный оператор when()

enum class Operation{

    ADD, SUBTRACT, MULTIPLY
}
fun operate(n1:Int,n2:Int,op:Operation):Int{
    return when(op){
        Operation.ADD->n1+n2
        Operation.SUBTRACT->n1-n2
        Operation.MULTIPLY->n1*n2
    }
}

////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////


fun main(){
    val a =Day.Monday
    println(a)
    println(Day.Tuesaday)
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    val b=Day1.Monday
    println(b.value)
    println(Day1.Monday.value)
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    val c=Day2.Friday
    val d=Day2.Monday
    println(c.info(d))
    println(d.info(c))

//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    val day1= Day4.FRIDAY
    println(day1.name)        // FRIDAY
    println(day1.ordinal)     // 4



    ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    //valueOf(value: String): возвращает объект перечисления по названию константы
    //
    //values(): возвращает массив констант текущего перечисления
    for(day in Day.values())
        println(day)

    //println(Day.valueOf("FRIDAY"))

    ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    DayTime.Day.info()     // День
    DayTime.Night.info()   // Ночь

    ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    val f=Operation.MULTIPLY
    println(operate(1,2,f))

}
