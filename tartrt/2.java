import java.util.Scanner;

public class exercicio2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int n1, n2;
        double divisao;

        System.out.print("Digite o primeiro numero: ");
        n1 = entrada.nextInt();

        System.out.print("Digite o segundo numero: ");
        n2 = entrada.nextInt();

        System.out.println("Soma: " + (n1 + n2));
        System.out.println("Subtracao: " + (n1 - n2));
        System.out.println("Multiplicacao: " + (n1 * n2));

        if (n2 != 0) {
            divisao = (double) n1 / n2;
            System.out.println("Divisao: " + divisao);
        } else {
            System.out.println("Nao e possivel dividir por zero.");
        }

        entrada.close();
    }
}