package st
import kotlinx.coroutines.*
import java.time.format.DateTimeFormatter

fun main()= runBlocking{
    val students= mutableListOf<student>()
    println("Введите сколько студентов хотите ввести")
    val s= readln()!!.toInt()
    repeat (s){i->
        println("---------Ввод данных для студента №${i+1}---------")

        print("Введите имя: ");val n= readln()
        print("Введите отчество: "); val o= readln()
        print("Введите фамилию: "); val f= readln()
        print("Введите пол: "); val g= readln()
        print("Введите Группу: "); val gr= readln()
        print("Введите дату рождения (дд.мм.гггг): "); val dt= readln()
        print("Введите рост: ");val r= readln()!!.toDouble()
        print("Введите вес: "); val v= readln()!!.toDouble()
        print("Введите вид спорта: "); val vs= readln()
        students.add(student(n,o,f,g,gr,dt,r,v,vs))
    }
    print("\nСколько раз хотите запустить задачу?")
    val n= readln()!!.toInt()
    print("--------Обработка массива---------")
    println()
    for (stu in students){
        stu.printInfo()
        stu.zaderzhka()

        launch {
            stu.startcour(n)
        }
    }
}