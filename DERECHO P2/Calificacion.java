import java.util.Scanner;
public class Calificacion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int aprobados = 0;
        int reprobados = 0;
        int suma = 0;
        int calif;
        for(int i = 1; i <= 5; i++){
            System.out.print("Calificacion del alumno " + i + ": ");
            calif = sc.nextInt();
            suma = suma + calif;
            if(calif >= 6){
                aprobados++;
            } else {
                reprobados++;
            }
        }
        double promedio = suma / 5.0;
        System.out.println("Aprobados: " + aprobados);
        System.out.println("Reprobados: " + reprobados);
        System.out.println("Promedio Grupal: " + promedio);
    }
}
