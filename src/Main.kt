fun main(){
    println("digite um número inteiro:")
    val num = readLine()?.toIntOrNull()

    if(num == null){
        print("número inválido")
    }else{
        if(num % 2 == 0){
            print("seu número é par")
        }else{
            print("seu número é ímpar")
        }
    }
}