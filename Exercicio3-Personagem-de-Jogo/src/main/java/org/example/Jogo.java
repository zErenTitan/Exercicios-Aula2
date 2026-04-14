import java.util.Scanner;

class Personagem {

    String nome;
    int vida = 100;
    int energia = 50;

    void atacar() {
        energia -= 10;
        System.out.println("Ataque realizado!");
    }

    void defender() {
        energia -= 5;
        System.out.println("Defendendo!");
    }

    void descansar() {
        energia += 10;
        System.out.println("Descansando...");
    }

    void mostrarStatus() {
        System.out.println("Vida: " + vida);
        System.out.println("Energia: " + energia);
    }
}

public class Jogo {

    public static void main(String[] args) {

        Personagem p = new Personagem();
        Scanner sc = new Scanner(System.in);

        while (p.vida > 0) {

            System.out.println("1-Atacar 2-Defender 3-Descansar 4-Status");
            int op = sc.nextInt();

            switch (op) {
                case 1: p.atacar(); break;
                case 2: p.defender(); break;
                case 3: p.descansar(); break;
                case 4: p.mostrarStatus(); break;
            }
        }
    }
}