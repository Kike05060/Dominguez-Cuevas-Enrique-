import java.util.Scanner;
public class Sueldo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nombres = new String[4];
        double[][] sueldos = new double[4][3];
        double[] totalEmpleado = new double[4];
        for(int i = 0; i < 4; i++){
            System.out.print("Nombre del empleado " + (i+1) + ": ");
            nombres[i] = sc.next();

            for(int j = 0; j < 3; j++){
                System.out.print("Sueldo del mes " + (j+1) + ": ");
                sueldos[i][j] = sc.nextDouble();
                totalEmpleado[i] += sueldos[i][j];
            }

            System.out.println();
        }



