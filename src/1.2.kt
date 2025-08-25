import java.lang.Math.*

fun main(){
    var x1 = (0..10).random().toDouble()
    var y1 = (0..10).random().toDouble()
    var x2 = (0..10).random().toDouble()
    var y2 = (0..10).random().toDouble()

    var dist = sqrt(pow((x2 - x1), 2.0) + pow((y2 - y1), 2.0))

    println("minha posição:($x1, $y1)")
    println("posição inimigo:($x2, $y2)")
    println("distância: $dist")

    if(dist <= 5){
        println("o inimigo está no modo ataque")
    }
}