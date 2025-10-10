algoritmo Exercicio5
    inteiro idade;
        inicio
            escreva("Digite sua idade: ")
            leia(idade)

            se(idade < 16){
                escreva("Não-eleitor")
                leia(idade)
            }senao se(idade >= 18 e idade <= 65){
                leia(idade)
                escreva("Eleitor obrigatório")
            }senao se(idade >= 16 e idade <= 18 ou idade > 65){
                leia(idade)
                escreva("Eleitor facultativo")
            }
        fim