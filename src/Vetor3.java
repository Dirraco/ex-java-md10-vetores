import java.util.Scanner;

public class Vetor3 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String nome;
        System.out.println("Digite um nome: ");
        nome = scanner.nextLine();

        String invertido = "";

        for (int i = nome.length() - 1; i >= 0; i--) {
            char letra = nome.charAt(i);
            invertido = invertido + letra;
        }
        System.out.println(invertido);
    }
}