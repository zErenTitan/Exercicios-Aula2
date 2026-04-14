class Experimento {

    int numero;
    String resultado;

    void analisar() {

        if (numero % 5 == 0)
            resultado = "Instável";

        else if (numero % 2 == 0)
            resultado = "Estável";

        else
            resultado = "Normal";

        System.out.println("Experimento " + numero + ": " + resultado);
    }
}

public class Lab {

    public static void main(String[] args) {

        for (int i = 1; i <= 10; i++) {

            Experimento e = new Experimento();
            e.numero = i;
            e.analisar();
        }
    }
}