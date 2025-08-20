import java.util.Scanner;

public class ExExtraVetor3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a quantidade de elementos do array:");
        int quantidade = scanner.nextInt();

        int[] array = new int[quantidade];
        System.out.println("Digite os " + quantidade + " elementos do array, um por um:");
        for (int i = 0; i < quantidade; i++) {
            array[i] = scanner.nextInt();
        }

        System.out.println("Digite o número de posições k para a rotação (k >= 0):");
        int k = scanner.nextInt();

        scanner.close();

        rotacionarArray(array, k);

        System.out.println("Array após a rotação:");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

    public static void rotacionarArray(int[] array, int k) {
        if (array == null || array.length <= 1 || k <= 0) {
            return;
        }

        int n = array.length;
        k = k % n;

        for (int i = 0; i < k; i++) {
            int ultimoElemento = array[n - 1];
            for (int j = n - 1; j > 0; j--) {
                array[j] = array[j - 1];
            }
            array[0] = ultimoElemento;
        }
    }
}