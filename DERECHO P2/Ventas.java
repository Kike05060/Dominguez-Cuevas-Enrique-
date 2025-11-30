import java.util.Scanner;
public class Ventas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] ventas = new double[7];
        double total = 0;
        int diaMayor = 0; 
        for(int i = 0; i < 7; i++){
            System.out.print("Venta del dia " + (i+1) + ": ");
            ventas[i] = sc.nextDouble();
            total = total + ventas[i];
            if(ventas[i] > ventas[diaMayor]){
                diaMayor = i;
            }
        }

        System.out.println("\nVenta total de la semana: $" + total);
        System.out.println("El dia con mayor venta fue el dia " + (diaMayor + 1) +
                           " con $" + ventas[diaMayor]);
    }
}
