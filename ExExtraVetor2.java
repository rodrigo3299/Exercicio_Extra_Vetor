import java.util.Scanner;

public class ExExtraVetor2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a quantidade de elementos do array:");
        int quantidade = scanner.nextInt();

        int[] array = new int[quantidade];
        System.out.println("Digite os " + quantidade + " elementos do array, um por um:");
        for (int i = 0; i < quantidade; i++) {
            array[i] = scanner.nextInt();
        }

        scanner.close();

        if (isPalindromo(array)) {
            System.out.println("O array é um palíndromo.");
        } else {
            System.out.println("O array não é um palíndromo.");
        }
    }

    public static boolean isPalindromo(int[] array) {
        int esquerda = 0;
        int direita = array.length - 1;

        while (esquerda < direita) {
            if (array[esquerda] != array[direita]) {
                return false;
            }
            esquerda++;
            direita--;
        }
        return true;
    }
}