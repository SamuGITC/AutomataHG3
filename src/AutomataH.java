
    import java.util.Scanner;

public class AutomataH {

    private static final String[] estados = {
        "L", "H", "S", "Z", "O", "G", "R",
        "SS", "ZS", "OS", "GS", "RS", "M"
    };

    private static final String[] alfabeto = {
        "p", "c", "h", "i", "n",
        "py", "cy", "hx", "ix", "nx", ""
    };

    private static final String matriz[][] = {

        // p    c    h    i    n    py   cy   hx   ix   nx   ""
        {"H", "M", "M", "M", "M", "M", "M", "M", "M", "M", "M"}, // L

        {"S", "Z", "O", "G", "R", "M", "M", "M", "M", "M", "M"}, // H

        {"S", "M", "M", "M", "M", "SS","M", "M", "M", "M", "M"}, // S

        {"M", "Z", "M", "M", "M", "M", "ZS","M", "M", "M", "M"}, // Z

        {"M", "M", "O", "M", "M", "M", "M", "OS","M", "M", "M"}, // O

        {"M", "M", "M", "G", "M", "M", "M", "M", "GS","M", "M"}, // G

        {"M", "M", "M", "M", "R", "M", "M", "M", "M", "RS","M"}, // R

        {"M", "M", "M", "M", "M", "SS","M", "M", "M", "M", "M"}, // SS

        {"M", "M", "M", "M", "M", "M", "ZS","M", "M", "M", "M"}, // ZS

        {"M", "M", "M", "M", "M", "M", "M", "OS","M", "M", "M"}, // OS

        {"M", "M", "M", "M", "M", "M", "M", "M", "GS","M", "M"}, // GS

        {"M", "M", "M", "M", "M", "M", "M", "M", "M", "RS","M"}, // RS

        {"M", "M", "M", "M", "M", "M", "M", "M", "M", "M", "M"}  // M
    };

    public void iniciarExperimento() {

        Scanner scanner = new Scanner(System.in);

        String estadoActual = "L";

        System.out.println("La hormiga nace en estado: " + estadoActual);

        while (true) {

            System.out.println("\nTipos de comida:");
            System.out.println("p, c, h, i, n, py, cy, hx, ix, nx");

            System.out.print("Ingresa la comida: ");
            String comida = scanner.nextLine().trim();

            int fila = getIndexEstado(estadoActual);
            int columna = getIndexAlfabeto(comida);

            if (fila == -1 || columna == -1) {

                estadoActual = "M";

            } else {

                String estadoAnterior = estadoActual;

                estadoActual = matriz[fila][columna];

                System.out.println(
                    "δ(" + estadoAnterior + "," + comida + ") = " + estadoActual
                );
            }

            if (estadoActual.equals("M")) {

                System.out.println("\nLa hormiga ha muerto.");
                System.out.println("--- Fin del experimento ---");
                break;
            }
        }

        scanner.close();
    }

    private int getIndexEstado(String estado) {

        for (int i = 0; i < estados.length; i++) {

            if (estados[i].equals(estado)) {
                return i;
            }
        }

        return -1;
    }

    private int getIndexAlfabeto(String entrada) {

        for (int i = 0; i < alfabeto.length; i++) {

            if (alfabeto[i].equals(entrada)) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        AutomataH experimento = new AutomataH();

        experimento.iniciarExperimento();
    }
}

