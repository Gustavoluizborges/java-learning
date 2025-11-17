algoritmo Exercicio9
    inicio
        real converteDolar(real valorReais, real cotacaoDolar) {
            retorna valorReais / cotacaoDolar;
        }

                escreva("Digite o valor em reais: R$ ");
                real valorReais
                leia(valorReais)
        
                escreva("Digite a cotação do dólar: R$ ");
                real cotacaoDolar
                leia(cotacaoDolar)
        
                real valorDolar = converteDolar(valorReais, cotacaoDolar);
                escreva("Valor em dólar: $" + valorDolar);
    fim