algoritmo Exercicio2
    real valorProduto, valorDesconto, valorFinal
    inicio
        escreva("Digite o valor do produto: ");
        leia(valorProduto);

        valorDesconto = valorProduto / 10
        valorFinal = (valorDesconto - valorProduto) * -1
        

        escreva("O valor do produto com desconto é: " + valorFinal)

    fim