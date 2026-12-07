import java.util.Scanner;

public class Calculadora {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("===== CALCULADORA JAVA =====");

        System.out.print("Digite o primeiro número: ");
        double numero1 = scanner.nextDouble();

        System.out.print("Digite o operador(+, -, *, /): ");
        char operador = scanner.next().charAt(0);

        System.out.print("Digite o segundo número: ");
        double numero2 = scanner.nextDouble();

        double resultado = 0;
        boolean operacaoValida = true;

        switch (operador) {
            case '+': resultado = numero1 + numero2; break;
            case '-': resultado = numero1 - numero2; break;
            case '*': resultado = numero1 * numero2; break;
            case '/': if (numero2 != 0) {
                resultado = numero1 / numero2;
                } else {
                System.out.println("Erro: Divisão Por Zero!");
                operacaoValida = false;
            } break;

            default:
                System.out.println("Operador Inválido!");
                operacaoValida = false;
        }

        if (operacaoValida) {
            System.out.printf("Resultado: %.2f%n", resultado);
        }

        scanner.close();


    }
}
