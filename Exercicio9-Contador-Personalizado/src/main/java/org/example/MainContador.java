class Contador {

    int inicio;
    int fim;

    void contar() {

        for (int i = inicio; i <= fim; i++) {

            if (i % 7 == 0) {
                continue;
            }

            System.out.println(i);
        }
    }
}

public class MainContador {

    public static void main(String[] args) {

        Contador c = new Contador();

        c.inicio = 1;
        c.fim = 30;

        c.contar();
    }
}