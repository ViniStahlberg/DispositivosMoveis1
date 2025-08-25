fun main(){
    print("digite uma palavra para ver se é palíndromo ou não")
    val word = readLine()

    if(word == word?.reversed()){
        print("é um palíndromo")
    }else{
        print("não é um palíndromo")
    }
}