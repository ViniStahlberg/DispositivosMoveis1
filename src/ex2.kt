fun main(){
    println("digite o primeiro valor")
    val num1 = readLine()?.toInt()
    println("digite o segundo valor")
    val num2 = readLine()?.toInt()
    println("digite o terceiro valor")
    val num3 = readLine()?.toInt()
    var menor = 0

    if(num1 != null && num2 != null && num3 != null){
        if(num1 <= num2 && num1 <= num3){
            menor = num1
        }else{
            if(num2 <= num1 && num2 <= num3){
                menor = num2
            }else{
                menor = num3
            }
        }
    }

    print("$menor")
}