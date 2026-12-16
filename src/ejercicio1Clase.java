import java.util.Scanner;
public class ejercicio1Clase {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce el título de la película");
        String name = sc.nextLine();

        System.out.println("Introduce la cantidad de entradas que deseas comprar");
        int entradas = sc.nextInt();

        System.out.println("Introduce la edad del comprador");
        int  edad = sc.nextInt();

        System.out.println("¿Tienes carnet de estudiante? (true/false)");
        boolean myBoolean = sc.nextBoolean();

        double precioBase = 8.50;
        double subtotal = entradas * precioBase;

        double descuento = 0;
                
        if (edad < 12){
            descuento = subtotal * 0.50;
        } else if (edad >= 12 && edad <= 25 == true) {
            
        }double total = subtotal - descuento;


    }
}
