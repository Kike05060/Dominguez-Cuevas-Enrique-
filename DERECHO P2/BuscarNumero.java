import java.util.Scanner;
public class BuscarNumero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[8];
        int buscado;
        boolean encontrado = false;
        for(int i = 0; i < 8; i++){
            System.out.print("Ingresa el numero " + (i+1) + ": ");
            numeros[i] = sc.nextInt();
        }
        System.out.print("\n¿Que numero quieres buscar?: ");
        buscado = sc.nextInt();
        for(int i = 0; i < 8; i++){
            if(numeros[i] == buscado){
                encontrado = true;
                break;
            }
        }
        if(encontrado){
            System.out.println("El numero SI existe en el arreglo.");
        } else {
            System.out.println("El numero NO existe en el arreglo.");
        }
    }
}
