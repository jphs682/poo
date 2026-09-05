import java.util.Scanner;

public class Programa {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite um número inteiro: ");
        int numero1 = teclado.nextInt();

        System.out.println("Digite outro número inteiro: ");
        int numero2 = teclado.nextInt();

        System.out.println("Os números digitados foram: " + numero1 + " e " + numero2);

        Calculadora calc = new Calculadora();
        calc.somar(numero1, numero2);
        calc.subtrair(numero1, numero2);
        calc.multiplicar(numero1, numero2);
        calc.dividir(numero1, numero2);

        teclado.close();
    }
}
