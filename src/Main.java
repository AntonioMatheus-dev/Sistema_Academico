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
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            try {
                opcao = sc.nextInt();
                sc.nextLine(); 

                switch(opcao) {
                    case 1:
                        System.out.print("Nome do aluno: ");
                        String nomeAluno = sc.nextLine();
                        System.out.print("Idade do aluno: ");
                        int idadeAluno = sc.nextInt();
                        System.out.print("Nota do aluno: ");
                        double nota = sc.nextDouble();

                        if(nota < 0 || nota > 10) {
                            throw new Exception("Nota inválida! Deve estar entre 0 e 10.");
                        }

                        alunos.add(new Aluno(nomeAluno, idadeAluno, nota));
                        System.out.println("Aluno cadastrado com sucesso!");
                        break;

                    case 2:
                        System.out.print("Nome do professor: ");
                        String nomeProf = sc.nextLine();
                        System.out.print("Idade do professor: ");
                        int idadeProf = sc.nextInt();
                        sc.nextLine(); // limpar buffer
                        System.out.print("Disciplina: ");
                        String disciplina = sc.nextLine();

                        professores.add(new Professor(nomeProf, idadeProf, disciplina));
                        System.out.println("Professor cadastrado com sucesso!");
                        break;

                    case 3:
                        System.out.println("\n--- Lista de Alunos ---");
                        if(alunos.isEmpty()) {
                            System.out.println("Nenhum aluno cadastrado.");
                        } else {
                            for(Aluno a : alunos) {
                                a.exibirInfo();
                            }
                        }
                        break;

                    case 4:
                        System.out.println("\n--- Lista de Professores ---");
                        if(professores.isEmpty()) {
                            System.out.println("Nenhum professor cadastrado.");
                        } else {
                            for(Professor p : professores) {
                                p.exibirInfo();
                            }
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

        } while(opcao != 0);

        sc.close();
    }
}

