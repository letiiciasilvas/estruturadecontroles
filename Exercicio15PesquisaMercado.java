import java.util.Scanner;

public class Exercicio15PesquisaMercado {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int totalPessoas = 10;
        int sim = 0, nao = 0;
        int mulheresSim = 0;
        int homens = 0, homensNao = 0;

        
        for (int i = 1; i <= totalPessoas; i++) {
            System.out.println("\nEntrevistado " + i + ":");

            System.out.print("Informe o sexo (M/F): ");
            char sexo = scanner.next().toUpperCase().charAt(0);

            System.out.print("Resposta sobre o produto (S/N): ");
            char resposta = scanner.next().toUpperCase().charAt(0);

            
            if (resposta == 'S') {
                sim++;
                if (sexo == 'F') {
                    mulheresSim++;
                }
            } else if (resposta == 'N') {
                nao++;
                if (sexo == 'M') {
                    homensNao++;
                }
            }

            if (sexo == 'M') {
                homens++;
            }
        }

        
        double porcentagemHomensNao = (homens > 0) ? ((double) homensNao / homens) * 100 : 0;

        
        System.out.println("\n===== RESULTADOS DA PESQUISA =====");
        System.out.println("Número de pessoas que responderam 'SIM': " + sim);
        System.out.println("Número de pessoas que responderam 'NÃO': " + nao);
        System.out.println("Número de mulheres que responderam 'SIM': " + mulheresSim);
        System.out.println("Porcentagem de homens que responderam 'NÃO': " + porcentagemHomensNao + "%");

        scanner.close();
    }
}