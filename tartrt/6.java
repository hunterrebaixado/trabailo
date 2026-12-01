import java.util.Scanner;

public class exercicio6 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String nome;
        int idade;
        boolean contaAtiva;

        System.out.print("Digite seu nome: ");
        nome = entrada.nextLine();

        System.out.print("Digite sua idade: ");
        idade = entrada.nextInt();

        System.out.print("Sua conta esta ativa? (true/false): ");
        contaAtiva = entrada.nextBoolean();

        System.out.println("\n--- Dados do usuario ---");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Conta ativa: " + contaAtiva);

        entrada.close();
    }
}