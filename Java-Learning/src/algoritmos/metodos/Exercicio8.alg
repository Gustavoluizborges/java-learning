algoritmo Exercicio8
    inicio
        real valorCofre(inteiro vinteCinco, inteiro dez, inteiro cinco) {
             real total = vinteCinco * 0.25 + dez * 0.10 + cinco * 0.05;
             retorna total;
        }
        
                escreva("Quantidade de moedas de 25 centavos: ");
                inteiro moedas25
                leia(moedas25)
        
                escreva("Quantidade de moedas de 10 centavos: ");
                inteiro moedas10
                leia(moedas10)
        
                escreva("Quantidade de moedas de 5 centavos: ");
                inteiro moedas5
                leia(moedas5)
        
                real totalReais = valorCofre(moedas25, moedas10, moedas5);
                escreva("Valor total em reais: R$ " + totalReais);
    fim