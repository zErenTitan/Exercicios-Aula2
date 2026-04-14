import java.util.Scanner;

class Bomba {

    int tempo;
    boolean armada = true;

    void iniciar() {

        Scanner sc = new Scanner(System.in);

        while (tempo > 0 && armada) {

            System.out.println("Tempo restante: " + tempo);

            System.out.println("Digite o código para desarmar ou qualquer número para continuar:");
            int codigo = sc.nextInt();

            if (codigo == 1234) {
                desarmar();
            }

            tempo--; // diminui o tempo a cada ciclo
        }

        if (tempo == 0 && armada) {
            System.out.println("BOOM! A bomba explodiu.");
        }
    }

    void desarmar() {
        armada = false;
        System.out.println("Bomba desarmada com sucesso!");
    }
}

public class Main {

    public static void main(String[] args) {

        Bomba b = new Bomba();
        b.tempo = 10;

        b.iniciar();
    }
}