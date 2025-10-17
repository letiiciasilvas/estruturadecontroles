import java.util.Scanner;

public class Exercicio23 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;
        
        System.out.println("--- Exercício 23: Menu de Opções Salariais ---");
        
        try {
           
            do {
                System.out.println("\nMenu de Opções:");
                System.out.println("1. Novo salário (com reajuste por faixa)");
                System.out.println("2. Férias (salário + 1/3)");
                System.out.println("3. Décimo terceiro (proporcional aos meses)");
                System.out.println("4. Sair");
                System.out.print("Escolha uma opção: ");
                
                if (scanner.hasNextInt()) {
                    opcao = scanner.nextInt();
                    
                    if (opcao >= 1 && opcao <= 3) {
                        System.out.print("Digite o salário atual: R$");
                        double salario = scanner.nextDouble();
                        
                        switch (opcao) {
                            case 1: 
                                double reajuste;
                                if (salario <= 210.0) {
                                    reajuste = 0.15; // 15%
                                } else if (salario <= 600.0) {
                                    reajuste = 0.10; // 10%
                                } else {
                                    reajuste = 0.05; // 5%
                                }
                                double novoSalario = salario * (1 + reajuste);
                                System.out.printf("Reajuste de %.0f%%%n", reajuste * 100);
                                System.out.printf("Novo Salário: R$%.2f%n", novoSalario);
                                break;

                            case 2: 
                                double valorFerias = salario + (salario / 3.0);
                                System.out.printf("Valor das Férias (Salário + 1/3): R$%.2f%n", valorFerias);
                                break;

                            case 3: 
                                System.out.print("Digite o número de meses trabalhados (1 a 12): ");
                                int meses = scanner.nextInt();
                                if (meses >= 1 && meses <= 12) {
                                    double decimoTerceiro = salario * meses / 12.0;
                                    System.out.printf("Décimo Terceiro (Proporcional a %d meses): R$%.2f%n", meses, decimoTerceiro);
                                } else {
                                    System.out.println("Número de meses inválido. Deve ser entre 1 e 12.");
                                }
                                break;
                        }
                    } else if (opcao == 4) {
                        System.out.println("Saindo do programa. Tchau!");
                    } else {
                        System.out.println("Opção inválida! Tente novamente (1 a 4).");
                    }
                } else {
                    System.out.println("Entrada inválida! Por favor, digite um número para a opção.");
                    scanner.next(); 
                    opcao = 0; 
                }
            } while (opcao != 4);
        } catch (java.util.InputMismatchException e) {
            System.out.println("Erro: Entrada inválida. Verifique se digitou números nos campos de salário e meses.");
        } finally {
            scanner.close(); 
        }
    }
}