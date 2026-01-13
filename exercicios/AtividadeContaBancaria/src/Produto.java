public class Produto {
    private String nome;
    private double preco;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public double getPreco() {
        return preco;
    }

    public void informacoesProduto(){
        System.out.println("Nome: " + getNome());
        System.out.println("Preço: " + getPreco());
    }

    public void aplicarDesconto(double percentual){
        double desconto = preco * (percentual / 100);
        preco -= desconto;

    }

    static void main() {
        Produto produto = new Produto();
        produto.setPreco(10);
        produto.setNome("Monster");

        produto.informacoesProduto();
        produto.aplicarDesconto(10);
        System.out.println( "Preço com desconto: " + produto.getPreco());


    }
}
