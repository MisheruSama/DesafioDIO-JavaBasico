import java.util.Scanner;
public class ContaTerminal {
    // atributos da conta bancária
    int numero;
    String agencia;
    String nomeCliente;
    double saldo;
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            ContaTerminal conta = new ContaTerminal();

            System.out.println("Digite o numero da conta abaixo");
            conta.numero = scanner.nextInt();

            System.out.println("Digite a Agencia abaixo");
            conta.agencia = scanner.next();

            System.out.println("Digite seu nome abaixo");
            conta.nomeCliente = scanner.next();

            System.out.println("Digite o saldo da conta abaixo");
            conta.saldo = scanner.nextDouble();

            System.out.println("Olá " + conta.nomeCliente + ", obrigado por criar uma conta em nosso banco, sua Agência é " + conta.agencia + ", conta " + conta.numero + " e seu saldo " + conta.saldo + " já está disponível para saque.");
        }
    }
}
