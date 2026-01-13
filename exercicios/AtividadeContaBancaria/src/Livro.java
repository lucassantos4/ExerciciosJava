public class Livro {
    private String titulo;
    private String autor;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void exibirDetalhes() {
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor);
    }

    static void main() {
        Livro livro1 = new Livro();{
            livro1.autor = "Juninho";
            livro1.titulo = "Juninho e o juninhos";
        }
        livro1.exibirDetalhes();
    }
}
