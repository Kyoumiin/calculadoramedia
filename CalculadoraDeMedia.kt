fun main() {
    print("Digite a primeira nota: ")
    val nota1 = readLine()!!.toDouble()

    print("Digite a segunda nota: ")
    val nota2 = readLine()!!.toDouble()

    val media = (nota1 + nota2) / 2

    println("Média: $media")

    if (media >= 7) {
        println("Aluno aprovado!")
    } else {
        println("Aluno reprovado!")
    }
}