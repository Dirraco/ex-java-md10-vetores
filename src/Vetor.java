import java.util.Scanner;

public class Vetor {

    public static void main(String[] args) {

        int n;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o valor de N: ");
        n = scanner.nextInt();

        int[] vetor = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Digite o valor da posição " + i + ": ");
            vetor[i] = scanner.nextInt();
            scanner.nextLine(); // limpa o ENTER pendente

        }

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (vetor[j] > vetor[j + 1]) {
                    int aux = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = aux;
                }

            }
        }
        exibirVetor(vetor);


        String nome;
        System.out.println("Digite um nome: ");
        nome = scanner.nextLine();

        int contador = 0;

        for (int i =0;i < nome.length();i++){

            char letra = nome.charAt(i);

            if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u'
                    || letra == 'A' || letra == 'E' || letra == 'I' || letra == 'O' || letra == 'U') {

                contador++;
            }

        }

        System.out.println("Quantidade de vogais: " + contador);

    }

    private static void exibirVetor(int[] vetor) {
        for (int i=0; i < vetor.length;i++){
            System.out.println(vetor[i]);
        }
    }
}