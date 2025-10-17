import java.util.Scanner;

public class Exercicio18 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String sexo; 
        int idade;
        double salario;
        
        double somaSalarios = 0;
        int contadorPessoas = 0;
        
        int maiorIdade = Integer.MIN_VALUE;
        int menorIdade = Integer.MAX_VALUE;
        
        double somaSalariosMulheres = 0;
        int contadorMulheres = 0;
        
        double menorSalario = Double.MAX_VALUE;
        String dadosPessoaMenorSalario = "Nenhum registro";
        
        
        System.out.println("Digite os dados. Para finalizar, digite idade negativa.");

        try {
            while (true) {
                System.out.print("Idade: ");
                idade = scanner.nextInt();

                if (idade < 0) {
                    break; 
                }
                
                System.out.print("Sexo (M/F): ");
                sexo = scanner.next().toUpperCase();
                
                System.out.print("Salário: ");
                salario = scanner.nextDouble();
                
               
                somaSalarios += salario;
                contadorPessoas++;
                
               
                if (idade > maiorIdade) {
                    maiorIdade = idade;
                }
                if (idade < menorIdade) {
                    menorIdade = idade;
                }
                
                
                if (sexo.equals("F") && salario <= 200.0) {
                    somaSalariosMulheres += salario;
                    contadorMulheres++;
                }
                
                
                if (salario < menorSalario) {
                    menorSalario = salario;
                    dadosPessoaMenorSalario = String.format("Idade: %d, Sexo: %s, Salário: R$%.2f", idade, sexo, salario);
                }
            }
            
            
            System.out.println("\n--- Resultados ---");
            
            if (contadorPessoas > 0) {
                double mediaSalarios = somaSalarios / contadorPessoas;
                System.out.printf("Média de salários do grupo: R$%.2f%n", mediaSalarios);
                System.out.printf("Maior idade: %d%n", maiorIdade);
                System.out.printf("Menor idade: %d%n", menorIdade);
                System.out.printf("Dados da pessoa com menor salário (R$%.2f): %s%n", menorSalario, dadosPessoaMenorSalario);
            } else {
                System.out.println("Nenhum dado válido foi inserido.");
            }
            
            if (contadorMulheres > 0) {
                double mediaSalariosMulheres = somaSalariosMulheres / contadorMulheres;
                System.out.printf("Média salarial das mulheres com salário até R$200: R$%.2f%n", mediaSalariosMulheres);
            } else {
                System.out.println("Nenhuma mulher com salário <= R$200 foi registrada.");
            }
        } catch (java.util.InputMismatchException e) {
            System.out.println("Erro: Entrada inválida. Verifique se digitou números em campos numéricos.");
        } finally {
            scanner.close(); 
           
        }
    }
}