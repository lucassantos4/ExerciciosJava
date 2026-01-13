public class Pessoa {
    String nome;
    int idade;
    String genero;

    void falaOlaMundo(){
        System.out.println("Ola. Mundo!");
    }

    void exibeCaracteristicasPessoa(){
        System.out.println("Meu nome é " + nome + ".");
        System.out.println("Minha idade é " + idade + ".");
        System.out.println("Meu genero é " + genero + ".");
    }

    static void main() {
        Pessoa pessoa1 = new Pessoa();
        pessoa1.nome = "Roberto";
        pessoa1.idade = 21;
        pessoa1.genero = "Masculino";

        pessoa1.exibeCaracteristicasPessoa();
        pessoa1.falaOlaMundo();

    }
}
