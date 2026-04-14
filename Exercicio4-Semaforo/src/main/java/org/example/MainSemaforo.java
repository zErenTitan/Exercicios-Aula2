import java.util.Scanner;

class Semaforo {

    String estado = "VERDE";

    void mudarEstado() {

        switch (estado) {

            case "VERDE":
                estado = "AMARELO";
                break;

            case "AMARELO":
                estado = "VERMELHO";
                break;

            case "VERMELHO":
                estado = "VERDE";
                break;
        }
    }

    void mostrarEstado() {
        System.out.println("Estado: " + estado);
    }
}

public class MainSemaforo {

    public static void main(String[] args) {

        Semaforo s = new Semaforo();

        for (int i = 0; i < 10; i++) {

            s.mostrarEstado();
            s.mudarEstado();
        }
    }
}