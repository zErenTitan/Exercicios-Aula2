import java.util.Scanner;

class Foguete {

    int combustivel;
    boolean climaBom;

    void verificarLancamento() {

        if (combustivel >= 50 && climaBom) {
            lancar();
        } else {
            System.out.println("Condições inválidas para lançamento.");
        }
    }

    void lancar() {
        System.out.println("Foguete lançado com sucesso!");
    }
}

public class MainFoguete {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Foguete f = new Foguete();

        System.out.println("Quantidade de combustível:");
        f.combustivel = sc.nextInt();

        System.out.println("Clima está bom? (true/false)");
        f.climaBom = sc.nextBoolean();

        f.verificarLancamento();
    }
}