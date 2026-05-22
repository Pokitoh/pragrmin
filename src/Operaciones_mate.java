import java.util.Scanner;
public class Operaciones_mate {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Vamos a usar los Operadores matematico +,-,*");

        System.out.println("Escribe un numero");
        int numero = scanner.nextInt();
        System.out.println("Escribe otro numero");
        int numero1 = scanner.nextInt();

        System.out.println("Suma " + (numero + numero1));
        System.out.println("Resta " + (numero - numero1));
        System.out.println("Multiplicacion " + (numero * numero1));
        System.out.println("Division " + ((double) numero / numero1));


    }

}
