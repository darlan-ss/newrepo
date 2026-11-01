import java.util.Scanner;

public class ConversorTemperatura {

    public void main(String[] args) {

                Scanner scanner = System.in != null ? new Scanner(System.in) : new Scanner(System.in);
                int opcao = -1;

                while (opcao != 0) {
                    exibirMenu();
                    if (scanner.hasNextInt()) {
                        opcao = scanner.nextInt();

                        if (opcao == 0) {
                            System.out.println("Saindo do conversor. Até logo!");
                            break;
                        }

                        if (opcao >= 1 && opcao <= 6) {
                            System.out.print("Digite o valor da temperatura: ");
                            if (scanner.hasNextDouble()) {
                                double valor = scanner.nextDouble();
                                processarConversao(opcao, valor);
                            } else {
                                System.out.println("Por favor, digite um número válido.");
                                scanner.next(); // Limpa entrada inválida
                            }
                        } else {
                            System.out.println("Opção inválida! Escolha entre 0 e 6.");
                        }
                    } else {
                        scanner.next();
                    }
                    System.out.println("----------------------------------------");
                }
                scanner.close();
            }

            public static void exibirMenu() {
                System.out.println("=== CONVERSOR DE TEMPERATURA ===");
                System.out.println("1. Celsius para Fahrenheit");
                System.out.println("2. Celsius para Kelvin");
                System.out.println("3. Fahrenheit para Celsius");
                System.out.println("4. Fahrenheit para Kelvin");
                System.out.println("5. Kelvin para Celsius");
                System.out.println("6. Kelvin para Fahrenheit");
                System.out.println("0. Sair");
                System.out.print("Escolha uma opção: ");
            }

            public static void processarConversao(int opcao, double valor) {
                double resultado = 0;
                String unidadeOrigem = "";
                String unidadeDestino = "";

                switch (opcao) {
                    case 1:
                        resultado = (valor * 9.0 / 5.0) + 32.0;
                        unidadeOrigem = "°C";
                        unidadeDestino = "°F";
                        break;
                    case 2:
                        resultado = valor + 273.15;
                        unidadeOrigem = "°C";
                        unidadeDestino = "K";
                        break;
                    case 3:
                        resultado = (valor - 32.0) * 5.0 / 9.0;
                        unidadeOrigem = "°F";
                        unidadeDestino = "°C";
                        break;
                    case 4:
                        resultado = ((valor - 32.0) * 5.0 / 9.0) + 273.15;
                        unidadeOrigem = "°F";
                        unidadeDestino = "K";
                        break;
                    case 5:
                        resultado = valor - 273.15;
                        unidadeOrigem = "K";
                        unidadeDestino = "°C";
                        break;
                    case 6:
                        resultado = ((valor - 273.15) * 9.0 / 5.0) + 32.0;
                        unidadeOrigem = "K";
                        unidadeDestino = "°F";
                        break;
                }

                System.out.printf("Resultado: %.2f %s = %.2f %s%n", valor, unidadeOrigem, resultado, unidadeDestino);
            }
        }




