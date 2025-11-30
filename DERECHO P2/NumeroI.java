import java.util.Scanner;
public class NumeroI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[10];
        for(int i = 0; i < 10; i++){
            System.out.print("Ingresa el numero " + (i+1) + ": ");
            numeros[i] = sc.nextInt();
        }
        System.out.println("\n--- Numeros en orden inverso ---");
        for(int i = 9; i >= 0; i--){
            System.out.println(numeros[i]);
        }
    }
}
