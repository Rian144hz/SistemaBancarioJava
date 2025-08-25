import java.util.Locale;
import java.util.Scanner;

class ContasBancarias {
    private String titular;
    private int numero;
    private double saldo;

    static double taxaDeSaque = 5.00;

    ContasBancarias(String titular, int numero) {
        this.titular = titular;
        this.numero = numero;
    }

    ContasBancarias() {
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public int getNumero() {
        return numero;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    private void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double depositar(double valor) {
        if (valor < 0) {
            System.out.println("❌ Impossível depositar esse valor.");
        } else {
            saldo += valor;
            System.out.println("✅ Depósito realizado com sucesso!");
        }
        return saldo;
    }

    public void sacar(double valor) {
        double valorComTaxa = valor + taxaDeSaque;
        if (valorComTaxa <= saldo) {
            saldo -= valorComTaxa;
            System.out.println("✅ Saque de R$" + valor + " realizado com sucesso!");
            System.out.printf("💸 Taxa de R$%.2f aplicada.%n", taxaDeSaque);
        } else {
            System.out.println("⚠️ Saldo insuficiente para sacar R$" + valor +
                    " + taxa de R$" + taxaDeSaque);
        }
    }

    static double alteraTaxaDeSaque(double novaTaxa) {
        taxaDeSaque = novaTaxa;
        System.out.println("💲 Nova taxa de saque definida para: R$" + novaTaxa);
        return taxaDeSaque;
    }
}


public class Programa11 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=============================================");
        System.out.println("🏦  Bem-vindo ao Banco RianSA");
        System.out.println("=============================================");

        System.out.print("📛 Informe o nome do titular: ");
        String titularDigitado = sc.nextLine();

        System.out.print("🔢 Informe o número da conta: ");
        int numeroDigitado = sc.nextInt();

        ContasBancarias c1 = new ContasBancarias(titularDigitado, numeroDigitado);
        sc.nextLine();
        System.out.print("💰 Deseja fazer um depósito inicial? (s/n) ");
        String resposta = sc.nextLine();

        if (resposta.equalsIgnoreCase("s")) {
            System.out.print("💵 Informe o valor do depósito inicial: ");
            double depositoInicial = sc.nextDouble();
            c1.depositar(depositoInicial);
        } else {
            System.out.println("🙏 Obrigado por usar o Banco RianSA! Volte sempre :)");
            sc.close();
            return;
        }
        System.out.println("\n---------------------------------------------");
        System.out.printf("💰 Saldo atual da conta %d do titular %s: R$%.2f%n",
                numeroDigitado, titularDigitado, c1.getSaldo());
        System.out.println("---------------------------------------------");

        System.out.printf("🔄 Saldo atualizado: R$%.2f%n", c1.getSaldo());

        System.out.print("💳 Quanto deseja sacar? (Taxa de saque R$5,00) ");
        double saqueDigitado = sc.nextDouble();
        c1.sacar(saqueDigitado);
        System.out.printf("🔄 Saldo atualizado: R$%.2f%n", c1.getSaldo());

        System.out.println("=============================================");
        System.out.println("🙏 Obrigado por usar o Banco RianSA! Volte sempre :)");
        System.out.println("=============================================");


    }
}
