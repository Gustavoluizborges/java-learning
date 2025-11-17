algoritmo Exercicio5
    inicio
         real calcularVelocidade(real distancia, real tempo) {
                retorna distancia / tempo;
         }

                para (inteiro i = 1; i <= 3; i++) {
                    escreva("Objeto " + i + ":");
                    escreva("Digite a distância percorrida (em metros): ");
                    real distancia
                    leia(distancia)
        
                    escreva("Digite o tempo gasto (em segundos): ");
                    real tempo
                    leia(tempo)
        
                    real velocidade = calcularVelocidade(distancia, tempo);
                    escreva("Velocidade do objeto " + i + ": " + velocidade + " m/s\n");
                }