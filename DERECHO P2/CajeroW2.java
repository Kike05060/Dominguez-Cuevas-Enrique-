import java.util.Scanner;

public class CajeroW2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double saldo = 5000;
        String seguir = "si";

        while(seguir.equalsIgnoreCase("si")){
            
            System.out.println("Tu saldo es: $" + saldo);
            System.out.print("Cuanto deseas retirar: ");
            double retiro = sc.nextDouble();

            if(retiro <= saldo){
                saldo = saldo - retiro;
                System.out.println("Retiro exitoso. Nuevo saldo: $" + saldo);
            } else {
                System.out.println("Saldo insuficiente.");
            }

            System.out.print("Deseas hacer otro retiro? (si/no): ");
            seguir = sc.next();
        }

        System.out.println("Gracias por usar el cajero.");
    }
}
