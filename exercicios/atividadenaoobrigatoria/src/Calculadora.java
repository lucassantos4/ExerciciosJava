public class Calculadora {

    public int dobrarValor(int valor) {
        return valor * 2;
    }

    static void main(String[] args) {
        Calculadora calculadora = new Calculadora();
        int resultado = calculadora.dobrarValor(5);
        System.out.println(resultado);
    }
}
