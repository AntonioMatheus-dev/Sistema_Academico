import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Aluno> alunos = new ArrayList<>();
        ArrayList<Professor> professores = new ArrayList<>();

        int opcao = 0;

        do {
            System.out.println("\n===== SISTEMA ACADÊMICO =====");
            System.out.println("1 - Cadastrar Aluno");
            System.out.println("2 - Cadastrar Professor");
            System.out.println("3 - Listar Alunos");
            System.out.println("4 - Listar Professores");
            System.out.println("5 - Catálogo de Alunos");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            try {
                opcao = sc.nextInt();
                sc.nextLine();

                switch (opcao) {
                    case 1:
                        System.out.print("Nome do aluno: ");
                        String nomeAluno = sc.nextLine();
                        System.out.print("Idade do aluno: ");
                        int idadeAluno = sc.nextInt();

                        alunos.add(new Aluno(nomeAluno, idadeAluno));
                        System.out.println("Aluno cadastrado com sucesso!");
                        break;

                    case 2:
                        System.out.print("Nome do professor: ");
                        String nomeProf = sc.nextLine();
                        System.out.print("Idade do professor: ");
                        int idadeProf = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Disciplina: ");
                        String disciplina = sc.nextLine();

                        professores.add(new Professor(nomeProf, idadeProf, disciplina));
                        System.out.println("Professor cadastrado com sucesso!");
                        break;

                    case 3:
                        System.out.println("\n--- Lista de Alunos ---");
                        if (alunos.isEmpty()) {
                            System.out.println("Nenhum aluno cadastrado.");
                        } else {
                            for (Aluno a : alunos) {
                                a.exibirInfo();
                            }
                        }
                        break;

                    case 4:
                        System.out.println("\n--- Lista de Professores ---");
                        if (professores.isEmpty()) {
                            System.out.println("Nenhum professor cadastrado.");
                        } else {
                            for (Professor p : professores) {
                                p.exibirInfo();
                            }
                        }
                        break;

                    case 5:
                        System.out.println("\n--- Menu alunos ---");
                        System.out.println("1 - Colocar Notas");
                        System.out.println("2 - Mostrar notas de aluno");
                        System.out.println("3 - Calcular média");
                        System.out.print("Escolha: ");
                        int escolha = sc.nextInt();
                        sc.nextLine();
                        switch (escolha) {
                            case 1:
                                System.out.print("Digite o nome do aluno: ");
                                String nomeBusca = sc.nextLine();
                                Aluno alunoEncontrado = null;
                                for (Aluno a : alunos) {
                                    
                                    if (a.getNome().equalsIgnoreCase(nomeBusca)) {
                                        alunoEncontrado = a;
                                        break;
                                    }
                                }
                                if (alunoEncontrado != null) {
                                    System.out.print("Digite a nota: ");
                                    float nota = sc.nextFloat();
                                    sc.nextLine();
                                    alunoEncontrado.adicionarNota(nota);
                                    System.out.println("Nota adicionada");
                                    
                                    if (alunoEncontrado.getNotas().size() == 4) {
                                        float media = alunoEncontrado.calcularMedia();
                                        System.out.printf("Média das 4 notas: %.2f\n", media);
                                       
                                        if (media < 7) {
                                            System.out.println("Aluno reprovado");
                                        } else {
                                            System.out.println("Aluno aprovad");
                                        }
                                    }
                                } else {
                                    System.out.println("Aluno não encontrado");
                                }
                                break;
                            case 2:
                                System.out.print("Digite o nome do aluno: ");
                                String nomeBuscaNotas = sc.nextLine();
                                Aluno alunoNotas = null;
                                for (Aluno a : alunos) {
                                    if (a.getNome().equalsIgnoreCase(nomeBuscaNotas)) {
                                        alunoNotas = a;
                                        break;
                                    }
                                }
                                if (alunoNotas != null) {
                                    alunoNotas.mostrarNotas();
                                } else {
                                    System.out.println("Aluno não encontrado");
                                }
                                break;
                            case 3:
                                System.out.print("Digite o nome do aluno: ");
                                String nomeBuscaMedia = sc.nextLine();
                                Aluno alunoMedia = null;
                                for (Aluno a : alunos) {
                                    if (a.getNome().equalsIgnoreCase(nomeBuscaMedia)) {
                                        alunoMedia = a;
                                        break;
                                    }
                                }
                                if (alunoMedia != null) {
                                    if (alunoMedia.getNotas().size() < 4) {
                                        System.out.println("O aluno precisa ter 4 notas para calcular a média");
                                    } else {
                                        float media = alunoMedia.calcularMedia();
                                        System.out.printf("Média das 4 notas: %.2f\n", media);
                                        if (media < 7) {
                                            System.out.println("Aluno reprovado");
                                        } else {
                                            System.out.println("Aluno aprovado");
                                        }
                                    }
                                } else {
                                    System.out.println("Aluno não encontrado");
                                }
                                break;
                            default:
                                System.out.println("Opção inválida");
                        }
                        break;

                    case 0:
                        System.out.println("Encerrando sistema...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }

            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
                sc.nextLine();
            }

        } while (opcao != 0);

        sc.close();
    }
}
