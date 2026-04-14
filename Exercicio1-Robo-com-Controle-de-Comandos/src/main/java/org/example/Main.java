import java.util.Scanner;

class Robo {

    String nome;
    int energia = 100;
    boolean ligado = false;

    void ligar() {
        ligado = true;
        System.out.println("Robô ligado.");
    }

    void desligar() {
        ligado = false;
        System.out.println("Robô desligado.");
    }

    void andar() {
        energia -= 10;
        System.out.println("Robô andando. Energia: " + energia);
    }

    void virarEsquerda() {
        energia -= 5;
        System.out.println("Robô virou à esquerda. Energia: " + energia);
    }

    void virarDireita() {
        energia -= 5;
        System.out.println("Robô virou à direita. Energia: " + energia);
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Robo r = new Robo();

        r.ligar();

        while (r.ligado) {

            System.out.println("\n1-Andar 2-Esquerda 3-Direita 4-Desligar");
            int op = sc.nextInt();

            switch (op) {
                case 1: r.andar(); break;
                case 2: r.virarEsquerda(); break;
                case 3: r.virarDireita(); break;
                case 4: r.desligar(); break;
            }

            if (r.energia <= 0) {
                System.out.println("Energia acabou!");
                r.desligar();
            }
        }
    }
}