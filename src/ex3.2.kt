fun main(){
    val x = (1..8).random()
    val y = (1..8).random()

    println("x = $x, y = $y")

    if((x+y) % 2 == 0){
        println("casa preta!")
    }else{
        println("casa branca!")
    }
}