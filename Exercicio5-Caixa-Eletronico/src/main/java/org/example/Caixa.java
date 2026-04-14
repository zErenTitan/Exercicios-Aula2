import java.util.Scanner;

class ContaBancaria {

    String titular;
    double saldo = 0;

    void depositar(double valor) {
        saldo += valor;
    }

    void sacar(double valor) {

        if (valor <= saldo)
            saldo -= valor;
        else
            System.out.println("Saldo insuficiente");
    }

    void verSaldo() {
        System.out.println("Saldo: " + saldo);
    }

    void reclamar() {
        System.out.println("Reclamação registrada.");
    }
}

public class Caixa {

    public static void main(String[] args) {

        ContaBancaria c = new ContaBancaria();
        Scanner sc = new Scanner(System.in);

        int op = 0;

        while (op != 5) {

            System.out.println("1-Depositar 2-Sacar 3-Ver saldo 4-Reclamar 5-Sair");
            op = sc.nextInt();

            switch (op) {

                case 1:
                    System.out.println("Valor:");
                    c.depositar(sc.nextDouble());
                    break;

                case 2:
                    System.out.println("Valor:");
                    c.sacar(sc.nextDouble());
                    break;

                case 3:
                    c.verSaldo();
                    break;

                case 4:
                    c.reclamar();
                    break;
            }
        }
    }
}