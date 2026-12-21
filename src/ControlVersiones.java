import java.util.Scanner;

public class ControlVersiones {

    public static void main(String[] args) {
        System.out.println("Inicio del proyecto");
        System.out.println("Trabajando con Git");
        System.out.println("Cambio realizado desde GitHub");
        System.out.println("Estamos trabajando en ramaDatos");
        Scanner teclado = new Scanner(System.in);
        System.out.print("Introduce un número entero: ");
        int numero = teclado.nextInt();
        System.out.println("Has introducido el número: " + numero);
        teclado.close();
    }
}
