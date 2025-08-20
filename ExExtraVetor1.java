import java.util.Scanner;

public class ExExtraVetor1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a quantidade de elementos: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Elemento [" + i + "]: ");
            arr[i] = sc.nextInt();
        }

        int serrilhado = 1;

        if (n > 1) {
            int menor = arr[0] < arr[1] ? 1 : 0;

            for (int i = 0; i < n - 1; i++) {
                if (arr[i] == arr[i + 1]) {
                    serrilhado = 0;
                    break;
                }

                if (menor == 1) {
                    if (!(arr[i] < arr[i + 1])) {
                        serrilhado = 0;
                        break;
                    }
                } else {
                    if (!(arr[i] > arr[i + 1])) {
                        serrilhado = 0;
                        break;
                    }
                }

                menor = 1 - menor;
            }
        }

        if (serrilhado == 1)
            System.out.println("O array é serrilhado!");
        else
            System.out.println("O array NÃO é serrilhado!");

    }
}