import java.util.Scanner;

public class vetor2 {
    public static void main(String[] args) {
        int n;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o valor de N: ");
        n = scanner.nextInt();

        int[] vetor = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Digite o valor da posição " + i + ": ");
            vetor[i] = scanner.nextInt();

        }

        for (int i = 0;i < vetor.length; i++) {
            if (vetor[i]  % 2 == 0) {
                vetor[i] = vetor[i] * 2;
            } else  {
                vetor[i] = vetor[i] * vetor[i];
            }
            System.out.println(vetor[i]);
        }
    }
}

