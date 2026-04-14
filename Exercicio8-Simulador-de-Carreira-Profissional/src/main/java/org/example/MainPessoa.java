import java.util.Scanner;

class Pessoa {

    String nome;
    String profissao;

    void escolherDestino(int opcao) {

        switch (opcao) {

            case 1:
                profissao = "Engenheiro";
                break;

            case 2:
                profissao = "Médico";
                break;

            case 3:
                profissao = "Professor";
                break;

            case 4:
                profissao = "Programador";
                break;

            default:
                profissao = "Indefinida";
        }

        System.out.println("Profissão escolhida: " + profissao);
    }
}

public class MainPessoa {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Pessoa p = new Pessoa();

        System.out.println("Digite seu nome:");
        p.nome = sc.nextLine();

        System.out.println("Escolha a profissão:");
        System.out.println("1 - Engenheiro");
        System.out.println("2 - Médico");
        System.out.println("3 - Professor");
        System.out.println("4 - Programador");

        int opcao = sc.nextInt();

        p.escolherDestino(opcao);
    }
}