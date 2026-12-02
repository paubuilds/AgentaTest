import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcion;

        System.out.println("===== AGENDA DE CONTACTOS =====");
        System.out.println("1. Añadir contacto");
        System.out.println("2. Mostrar contactos");
        System.out.println("3. Buscar contacto");
        System.out.println("4. Salir");
        System.out.print("Elige una opción: ");

        opcion = teclado.nextInt();

        System.out.println("Has seleccionado la opción: " + opcion);

        teclado.close();
    }
}