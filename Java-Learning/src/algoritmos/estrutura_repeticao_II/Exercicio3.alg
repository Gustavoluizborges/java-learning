algoritmo Exercicio3
            inteiro aprovados = 0;
            real soma = 0;
            inteiro contador = 0;
            real nota;
                inicio
                    escreva("Digite as 80 notas dos alunos (0 a 10):");

                    faça {
                        escreva("Nota " + (contador + 1) + ": ");
                        nota = sc.nextDouble();

                        se (nota < 0 ou nota > 10) {
                            escreva("Nota inválida! Digite um valor entre 0 e 10.");
                            continue;
                        }

                        soma += nota;

                        se (nota >= 6.0) {
                            aprovados++;
                        }

                        contador++;

                    } enquanto (contador < 80);

                    real media = soma / 80.0;

                    escreva("\nRESULTADOS:");
                    escreva("Aprovados: " + aprovados);
                    escreva("Média da turma: " + media);
                fim