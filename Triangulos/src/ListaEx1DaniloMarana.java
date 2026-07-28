import java.util.Scanner;

public class ListaEx1DaniloMarana {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Digite o número de níveis do triângulo: ");
        int niveis = scan.nextInt();

        System.out.println("Digite a quantidade de triângulos: ");
        int quantidadetriangulos = scan.nextInt();

        for (int i = 0; i < quantidadetriangulos; i++) {
            for (int j = 1; j <= niveis; j++) {
                for (int k = 0; k < j; k++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }

        scan.close();
    }
}
