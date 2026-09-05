public class Calculadora {

    public int resultado;

    public void somar(int numero1, int numero2) {
        resultado = numero1 + numero2;
        System.out.println("A Soma é: " + resultado);
    }

    public void subtrair(int numero1, int numero2) {
        resultado = numero1 - numero2;
        System.out.println("A Subtração é: " + resultado);
    }

    public void multiplicar(int numero1, int numero2) {
        resultado = numero1 * numero2;
        System.out.println("A Multiplicação é: " + resultado);
    }

    public void dividir(int numero1, int numero2) {
        if (numero2 == 0) {
            System.out.println("Não é possível dividir por zero.");
            return;
        }
        resultado = numero1 / numero2;
        System.out.println("A Divisão é: " + resultado);
    }
}
