import java.util.Scanner;

public class CajeroW {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int opcion;
        int adeudo = 1000;
        String seguir = "si";

        while(seguir.equalsIgnoreCase("si")){

            System.out.println("----- MENU -----");
            System.out.println("1. Consulta");
            System.out.println("2. Pago del mes");
            System.out.println("3. Pago de adeudo");
            System.out.println("4. Salir");
            System.out.print("Elige una opcion: ");
            opcion = sc.nextInt();

            if(opcion == 1){
                System.out.println("Su adeudo es de $" + adeudo);
            }
            else if(opcion == 2){
                System.out.println("Pago del mes realizado. Adeudo: $" + adeudo);
            }
            else if(opcion == 3){
                System.out.println("Pago de adeudo realizado. Adeudo: $" + adeudo);
            }
            else if(opcion == 4){
                System.out.println("Saliendo...");
                break;
            } else {
                System.out.println("Opcion no valida");
            }

            System.out.print("Desea hacer otro servicio? (si/no): ");
            seguir = sc.next();
        }

        System.out.println("Gracias por usar el cajero.");
    }
}
