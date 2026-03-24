package st
import kotlinx.coroutines.delay
class student(
    name:String,otch:String,fam:String,
    gender:String,group:String,datebirth:String,
    rost:Double,ves:Double,vidsport:String
) :basstud(name,otch,fam,gender,group, datebirth,rost,ves,vidsport){
    override fun printInfo() {
        println("Студент: $name $otch $fam, Группа: $group, Спорт:$vidsport")
    }
    override fun zaderzhka(){
        println("> > > [$fam] Подготовка данных (пауза 1 сек)")
        Thread.sleep(1000)
        println("> > > [$fam] Данные готовы.")
    }

    override suspend fun startcour(n: Int) {
        repeat(n) {i->
            delay(500)
            println("Корутин [$fam]:Тренировка по виду спорта: $vidsport Итерация: ${i+1}")
        }
    }
}