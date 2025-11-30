import java.util.Scanner;
public class Califi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] califs = new double[6];
        double suma = 0;
        for(int i = 0; i < 6; i++){
            System.out.print("Calificacion del alumno " + (i+1) + ": ");
            califs[i] = sc.nextDouble();
            suma = suma + califs[i];
        }
        double promedio = suma / 6;
        System.out.println("\n--- Calificaciones capturadas ---");
        for(int i = 0; i < 6; i++){
            System.out.println("Alumno " + (i+1) + ": " + califs[i]);
        }
        System.out.println("Promedio del grupo: " + promedio);
    }
}
