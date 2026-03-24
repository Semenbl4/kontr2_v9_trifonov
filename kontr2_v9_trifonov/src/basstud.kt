package st

abstract class basstud(
    val name:String,
    val otch:String,
    val fam:String,
    val gender:String,
    val group:String,
    val datebirth:String,
    val rost:Double,
    val ves:Double,
    val vidsport:String
):`interface` {
    abstract fun printInfo()
}