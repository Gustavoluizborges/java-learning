algoritmo Exercicio6
    inicio
         real aplicarDesconto(real valor) {
              retorna valor * 0.91;
         }
                escreva("Digite o valor do produto: ");
                real valor
                leia(valor)
        
                real valorComDesconto = aplicarDesconto(valor);
                escreva("Valor com desconto: R$ " + valorComDesconto);
    fim