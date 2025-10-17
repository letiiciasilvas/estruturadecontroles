import java.util.Scanner;

public class Exercicio20 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        System.out.println("--- Exercício 20: Menu de Médias ---");

        try {
            do {
                System.out.println("\nMenu de Opções:");
                System.out.println("1: Média aritmética (2 notas)");
                System.out.println("2: Média ponderada (3 notas e pesos)");
                System.out.println("3: Sair");
                System.out.print("Escolha uma opção: ");
                
                
                if (scanner.hasNextInt()) {
                    opcao = scanner.nextInt();
                    
                    switch (opcao) {
                        case 1:
                            System.out.print("Digite a primeira nota: ");
                            double n1 = scanner.nextDouble();
                            System.out.print("Digite a segunda nota: ");
                            double n2 = scanner.nextDouble();
                            double mediaAritmetica = (n1 + n2) / 2;
                            System.out.printf("Média Aritmética: %.2f%n", mediaAritmetica);
                            break;

                        case 2:
                            System.out.print("Digite a primeira nota (N1): ");
                            double mp_n1 = scanner.nextDouble();
                            System.out.print("Digite o peso de N1: ");
                            double mp_p1 = scanner.nextDouble();
                            
                            System.out.print("Digite a segunda nota (N2): ");
                            double mp_n2 = scanner.nextDouble();
                            System.out.print("Digite o peso de N2: ");
                            double mp_p2 = scanner.nextDouble();
                            
                            System.out.print("Digite a terceira nota (N3): ");
                            double mp_n3 = scanner.nextDouble();
                            System.out.print("Digite o peso de N3: ");
                            double mp_p3 = scanner.nextDouble();
                            
                            double somaProdutos = (mp_n1 * mp_p1) + (mp_n2 * mp_p2) + (mp_n3 * mp_p3);
                            double somaPesos = mp_p1 + mp_p2 + mp_p3;
                            
                            if (somaPesos > 0) {
                                double mediaPonderada = somaProdutos / somaPesos;
                                System.out.printf("Média Ponderada: %.2f%n", mediaPonderada);
                            } else {
                                System.out.println("A soma dos pesos deve ser maior que zero.");
                            }
                            break;

                        case 3:
                            System.out.println("Saindo do programa. Tchau!");
                            break;

                        default:
                            System.out.println("Opção inválida! Tente novamente (1, 2 ou 3).");
                            break;
                    }
                } else {
                    System.out.println("Entrada inválida! Por favor, digite um número para a opção.");
                    scanner.next(); 
                    opcao = 0; 
                }

            } while (opcao != 3);
        } catch (java.util.InputMismatchException e) {
            System.out.println("Erro: Entrada inválida durante a leitura das notas/pesos. Reinicie o programa.");
        } finally {
            scanner.close(); 
            
        }
    }
}