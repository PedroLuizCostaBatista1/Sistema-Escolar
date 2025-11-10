import java.util.Scanner;
import libs.Aluno;
import libs.Cores;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Aluno aluno = null;

        String nome, curso;
        int opcao, idade;
        double nota1, nota2;

        System.out.print("\033\143");
        System.out.println("Bem vindo(a) ao Sistema Escolar");

        do {
            System.out.println();
            System.out.println("Seleciona uma das opções abaixo");
            System.out.println();

            System.out.println("1 - Matricular o aluno");
            System.out.println("2 - Cancelar matricula do aluno");
            System.out.println("3 - Cadastrar notas do aluno");
            System.out.println("4 - Calcular media do aluno");
            System.out.println("5 - Verificar aprovacao do aluno");
            System.out.println("6 - Verificar maioridade do aluno");
            System.out.println("7 - Exibir informações de um aluno");
            System.out.println("8 - Sair");

            System.out.println();
            System.out.print("Opção: ");
            opcao = entrada.nextInt();

            System.out.print("\033\143");

            entrada.nextLine();

            switch (opcao) {
                case 1: {
                    if (aluno == null) {
                        System.out.print("Digite o nome do aluno: ");
                        nome = entrada.nextLine();
    
                        System.out.print("Digite a idade do aluno: ");
                        idade = entrada.nextInt();
    
                        entrada.nextLine();
    
                        System.out.print("Digite o curso do aluno que vai matricular: ");
                        curso = entrada.nextLine();
    
                        aluno = new Aluno(nome, idade, curso);
                        aluno.matricular();

                        System.out.print("\033\143");

                        System.out.println(Cores.verde + "O aluno " + aluno.getNome() + " foi matriculado com sucesso!" + Cores.branco);
                    } else {
                        if (!aluno.getMatriculado()) {
                            System.out.print("Digite o curso do aluno que vai matricular: ");
                            curso = entrada.nextLine();

                            aluno.setCurso(curso);
                            aluno.setMatriculado(true);

                            System.out.print("\033\143");

                            System.out.println(Cores.verde + "O aluno " + aluno.getNome() + " foi matriculado com sucesso no curso " + curso + "." + Cores.branco);
                        } else {
                            System.out.println(Cores.vermelho + "Erro. O aluno ja está matriulado." + Cores.branco);
                        }
                    }
                    break;
                }

                case 2: {
                    if (aluno != null) {
                        aluno.cancelarMatricula();
                    } else {
                        System.out.println(Cores.azul + "O aluno não está matriculado." + Cores.branco);
                    }
                    break;
                }

                case 3: {
                    if (aluno != null) {
                        if (aluno.getMatriculado()) {
                            System.out.print("Digite a primeira nota: ");
                            nota1 = entrada.nextDouble();
    
                            System.out.print("Digite a segunda nota: ");
                            nota2 = entrada.nextDouble();
    
                            aluno.cadastrarNotas(nota1, nota2);

                            System.out.print("\033\143");

                            System.out.println(Cores.verde + "Notas cadastradas com sucesso!" + Cores.branco);
                        } else {
                            System.out.println(Cores.vermelho + "Não é possivel cadastrar notas num aluno sem matricula" + Cores.branco);
                        }
                    } else {
                        System.out.println(Cores.azul + "O aluno não está matriculado." + Cores.branco);
                    }
                    break;
                }

                case 4: {
                    if (aluno != null) {
                        if (aluno.getMatriculado()) {
                            System.out.println("Media do aluno: " + aluno.calcularMedia());
                        } else {
                            System.out.println(Cores.vermelho + "Não é possivel calcular a media num aluno sem matricula" + Cores.branco);
                        }
                    } else {
                        System.out.println(Cores.azul + "O aluno não está matriculado." + Cores.branco);
                    }
                    break;
                }

                case 5: {
                    if (aluno != null) {
                        if (aluno.getMatriculado()) {
                            aluno.verificarAprovacao();
                        } else {
                            System.out.println(Cores.vermelho + "O aluno não está matriculado no curso" + Cores.branco);
                        }
                    } else {
                        System.out.println(Cores.azul + "O aluno não está matriculado." + Cores.branco);
                    }
                    break;
                }

                case 6: {
                    if (aluno != null) {
                        aluno.verificarMaioridade();
                    } else {
                        System.out.println(Cores.azul + "O aluno não está matriculado." + Cores.branco);
                    }
                    break;
                }

                case 7: {
                     if (aluno != null) {
                        aluno.exibirInformações();
                    } else {
                        System.out.println(Cores.azul + "O aluno não está matriculado." + Cores.branco);
                    }
                    break;
                }
            }
        } while (opcao != 8);

        System.out.println("Volte sempre!");

        entrada.close();
    }
}