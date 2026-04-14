import java.util.Scanner;

class Pizza {
    String sabor;
    double preco;
}

class Pedido {

    double total = 0;
    int quantidade = 0;

    void adicionarPizza(int opcao) {

        Pizza p = new Pizza();

        switch (opcao) {
            case 1:
                p.sabor = "Calabresa";
                p.preco = 30;
                break;

            case 2:
                p.sabor = "Mussarela";
                p.preco = 28;
                break;

            case 3:
                p.sabor = "Frango";
                p.preco = 32;
                break;
        }

        total += p.preco;
        quantidade++;

        System.out.println("Pizza adicionada: " + p.sabor);
    }

    void mostrarResumo() {
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Total: " + total);
    }
}

public class MainPizza {

    public static void main(String[] args) {

        Pedido pedido = new Pedido();
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 5; i++) {

            System.out.println("1-Calabresa 2-Mussarela 3-Frango");
            int op = sc.nextInt();

            pedido.adicionarPizza(op);
        }

        pedido.mostrarResumo();
    }
}