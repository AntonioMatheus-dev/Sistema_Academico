import java.util.ArrayList;

public class Aluno extends Pessoa {

    private float nota;
    private ArrayList<Float> notas = new ArrayList<>();

    public Aluno(String nome, int idade) {
        super(nome, idade);
    }

    public float getNota() {
        return nota;
    }

    public void setNota(float nota) {
        this.nota = nota;
    }

    public void adicionarNota(float nota) {
        notas.add(nota);
    }

    public ArrayList<Float> getNotas() {
        return notas;
    }

    public float calcularMedia() { // João: Essa função só é iniciada após o aluno ter as 4 notas
        if (notas.size() < 4)
            return 0;
        float soma = 0;
        for (int i = 0; i < 4; i++) {
            soma += notas.get(i);
        }
        return soma / 4.0f;
    }

    public void mostrarNotas() {
        if (notas.isEmpty()) {
            System.out.println("Nenhuma nota cadastrada.");
        } else {
            System.out.println("Notas do aluno " + this.getNome() + ":");
            for (Float n : notas) {
                System.out.println(n);
            }
        }
    }

    @Override
    public void exibirInfo() {
        System.out.println("Aluno: " + getNome() + " | Idade: " + getIdade());
    }

}
