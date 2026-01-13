public class Aluno {
    String nome;
    int idade;

    void fichaDoAluno() {
        System.out.println("Nome do aluno(a): " + nome + ".");
        System.out.println("Idade do aluno: " +idade + " anos.");
    }

    static void main(String[] args) {

        Aluno aluno1 = new Aluno();
        aluno1.nome = "Julia";
        aluno1.idade = 14;

        aluno1.fichaDoAluno();
    }
}
