public class Musica {
    String titulo;
    String artista;
    int anoDeLancamento;
    double avaliacao;
    int numAvaliacoes;


    void exibirFichaTecnica(){
        System.out.println("Titulo: " + titulo + ".");
        System.out.println("Nome do artista: " + artista + ".");
        System.out.println("Ano de lançamento: " + anoDeLancamento + ".");
        if (numAvaliacoes > 0) {
            System.out.println("Avaliação média: " + (avaliacao / numAvaliacoes));
        } else {
            System.out.println("Ainda sem avaliações");
        }
    }

    void avalia(double nota) {
        avaliacao += nota;
        numAvaliacoes++;

    }
    static void main() {
        Musica musica = new Musica();
        musica.titulo = "Mr. Tambourine Man";
        musica.artista = "Bob Dylan";
        musica.anoDeLancamento = 1965;

        musica.avalia(10);
        musica.avalia(7);
        musica.exibirFichaTecnica();
    }
}
