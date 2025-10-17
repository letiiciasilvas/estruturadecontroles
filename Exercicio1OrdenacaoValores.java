import java.util.Arrays;
import java.util.Scanner;

public class Exercicio1OrdenacaoValores {
    public static void main (String[] args){
        Scanner scan = new Scanner(System.in);
          for (int i = 1; i <= 5; i++) {
            System.out.println("\nGrupo " + i + ":");

            double[] valores = new double[4]; 

            for (int j = 0; j < 4; j++) {
                System.out.print("Digite o valor " + (j + 1) + ": ");
                valores[j] = scan.nextDouble();
            }

             System.out.print("Ordem lida: ");
            for (double v : valores) {
                System.out.print(v + " ");
            }
            System.out.println();
             double[] crescente = Arrays.copyOf(valores, valores.length);
            Arrays.sort(crescente);

            System.out.print("Ordem crescente: ");
            for (double v : crescente) {
                System.out.print(v + " ");
            }

            System.out.println();
            double[] decrescente = Arrays.copyOf(crescente, crescente.length);
            
            for (int j = 0; j < decrescente.length / 2; j++) {
                double temp = decrescente[j];
                decrescente[j] = decrescente[decrescente.length - 1 - j];
                decrescente[decrescente.length - 1 - j] = temp;
            }

             System.out.print("Ordem decrescente: ");
            for (double v : decrescente) {
                System.out.print(v + " ");
            }
            System.out.println();
        }

        scan.close();

    
      }
    }
 
