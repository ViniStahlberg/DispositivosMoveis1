fun main(){
    println("digite dois números e uma operação (+, -, *, /)")

    val num1 = readLine()?.toDoubleOrNull() ?: Double.NaN
    val num2 = readLine()?.toDoubleOrNull() ?: Double.NaN
    val op = readLine()

    var res = when (op){
        "+" -> num1 + num2
        "-" -> num1 - num2
        "*" -> num1 * num2
        "/" -> if(num2 != 0.0) num1 / num2 else null
        else -> null
    }

    print("$res")
}