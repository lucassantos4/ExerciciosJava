public class IdadePessoa {
    private String nome;
    private int idade;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void verificarIdade(){
        if (idade >= 18) {
            System.out.println("Voce e maior de idade");
        } else{
            System.out.println("voce e menor de idade");
        }
    }

    static void main() {
        IdadePessoa pessoa1 = new IdadePessoa();
        pessoa1.setNome("Lucas");
        pessoa1.setIdade(21);

        pessoa1.verificarIdade();
    }
}
