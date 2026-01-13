import java.time.LocalDate;

public class Carro {
    String modelo;
    int ano;
    String cor;

    void fichaTecnicaDoCarro() {
        System.out.println("Modelo do carro: " + modelo + ".");
        System.out.println("Ano do carro: " + ano + ".");
        System.out.println("Cor do carro: " + cor + ".");

    }

    void calcularIdadeDoCarro() {
        LocalDate dataAno = LocalDate.now();
        int anoAtual = dataAno.getYear();
        int idadeDoCarro = anoAtual - ano;
        System.out.println("Idade do carro: " + idadeDoCarro + " anos.");
    }

    static void main() {
        Carro carro1 = new Carro();
        carro1.modelo = "Ford Focus";
        carro1.ano = 2012;
        carro1.cor = "azul marinho";

        carro1.fichaTecnicaDoCarro();
        carro1.calcularIdadeDoCarro();
    }
}
