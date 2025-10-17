import java.util.Scanner;

public class Exercicio21 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int voto;
        
        int c1 = 0, c2 = 0, c3 = 0, c4 = 0; 
        int nulos = 0; 
        int brancos = 0; 
        int totalVotos = 0;
        
        System.out.println("--- Exercício 21: Contagem de Votos ---");
        System.out.println("Votação: 1-4 (Candidatos), 5 (Nulo), 6 (Branco). Finalize com 0.");

        try {
            while (true) {
                System.out.print("Digite seu voto (1 a 6, ou 0 para finalizar): ");
                
                if (!scanner.hasNextInt()) {
                    System.out.println("Entrada inválida! Digite um número inteiro.");
                    scanner.next(); 
                    continue; 
                }
                
                voto = scanner.nextInt();

                if (voto == 0) {
                    break; 
                }
                
                
                if (voto >= 1 && voto <= 4) {
                    switch (voto) {
                        case 1: c1++; break;
                        case 2: c2++; break;
                        case 3: c3++; break;
                        case 4: c4++; break;
                    }
                    totalVotos++;
                } else if (voto == 5) {
                    nulos++;
                    totalVotos++;
                } else if (voto == 6) {
                    brancos++;
                    totalVotos++;
                } else {
                    System.out.println("Voto inválido! Digite 1-4, 5 (Nulo), 6 (Branco) ou 0 (Sair).");
                }
            }
            
            
            System.out.println("\n--- Resultado da Votação ---");
            System.out.printf("Total de Votos: %d%n", totalVotos);
            System.out.printf("Candidato 1: %d votos%n", c1);
            System.out.printf("Candidato 2: %d votos%n", c2);
            System.out.printf("Candidato 3: %d votos%n", c3);
            System.out.printf("Candidato 4: %d votos%n", c4);
            System.out.printf("Votos Nulos: %d%n", nulos);
            System.out.printf("Votos Brancos: %d%n", brancos);
            
            if (totalVotos > 0) {
                double percNulos = (double) nulos / totalVotos * 100;
                double percBrancos = (double) brancos / totalVotos * 100;
                
                System.out.printf("Percentual de Nulos: %.2f%%%n", percNulos);
                System.out.printf("Percentual de Brancos: %.2f%%%n", percBrancos);
            } else {
                 System.out.println("Nenhum voto foi contabilizado.");
            }
        } catch (Exception e) {
            System.out.println("Ocorreu um erro inesperado durante a leitura dos dados.");
        } finally {
            scanner.close(); 
        }
    }
}