algoritmo Exercicio2
    inicio
        real calcularArea(real lado1, real lado2) {
                return lado1 * lado2;
        }
                
                escreva("Digite o lado 1 do retângulo: ");
                real lado1
                leia(lado1)
        
                escreva("Digite o lado 2 do retângulo: ");
                real lado2
                leia(lado2)
        
                real area = calcularArea(lado1, lado2);
                escreva("Área do retângulo: " + area);
    fim