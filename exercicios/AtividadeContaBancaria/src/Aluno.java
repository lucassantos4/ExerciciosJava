public class Aluno {
    private String nome;
    private double notas;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setNotas(double notas) {
        this.notas = notas;
    }

    public double getNotas() {
        return notas;
    }

    public double calcularMedia( double... valores){
        if (valores.length == 0) {
            return 0;
        }
        double soma = 0;
        for (double v : valores) {
            soma += v;
        }
        return soma / valores.length;
    }

    static void main() {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Lucas");
        aluno1.setNotas(0);
        System.out.println(aluno1.calcularMedia(10, 8));

    }
}
