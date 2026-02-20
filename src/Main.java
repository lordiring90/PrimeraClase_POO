import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // clase - objeto - instancia

        Scanner teclado = new Scanner(System.in);


        Vehiculo v1 = new Vehiculo();
        v1.setModelo("Mazda");
        v1.setNummotor("abc123");
        v1.setSerial("123456789");

        System.out.println(v1.toString());

        Vehiculo v2 = new Vehiculo("Ford","xyz","xyz987654321");

        System.out.println(v2.toString());

        //crear objeto  por datos ingresador por el usuario

        Vehiculo v3 = new Vehiculo();

        System.out.println("Ingrese el modelo del vehiculo");
        v3.setModelo(teclado.next());

        System.out.println("ingrese el numero del motor: ");
        v3.setNummotor(teclado.next());

        System.out.println("Ingrese el serial: ");
        v3.setSerial(teclado.next());

        System.out.println(v3.toString());



        //INVESTIGAZON DEL NEXT Y EL  NEXTLINE AQUI
        // 1. Uso de next() - Solo captura una palabra
        System.out.print("Escribe tu nombre y apellido: ");
        String nombre = teclado.next();
        // Si escribes "Juan Pérez", nombre será "Juan". "Pérez" se queda en el buffer.

        System.out.println("-> Guardado en 'nombre': " + nombre);

        // 2. Limpieza del Buffer
        // Esto es necesario para "limpiar" lo que quedó (el apellido y el Enter)
        teclado.nextLine();
        System.out.println("(Buffer limpio...)");

        // 3. Uso de nextLine() - Captura toda la frase
        System.out.print("Escribe una frase motivadora: ");
        String frase = teclado.nextLine();

        System.out.println("-> Guardado en 'frase': " + frase);

        teclado.close();





    }
}