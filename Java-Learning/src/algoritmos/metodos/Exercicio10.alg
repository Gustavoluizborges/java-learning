algoritmo Exercicio10
    inicio
        void mostrarIMC(real peso, real altura) {
            real imc = peso / (altura * altura);
            escreva("IMC: " + imc);
        }

        
                escreva("Digite o peso (kg): ");
                real peso
                leia(peso)
        
                escreva("Digite a altura (m): ");
                real altura
                leia(altura)
        
                mostrarIMC(peso, altura);
    fim