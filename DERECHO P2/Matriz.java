import java.util.Scanner;
public class Matriz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] alumnos = new int[3][4];
        int nivel, idioma;
            System.out.println("Estudiante " + i);

            System.out.print("Nivel (0=Basico, 1=Medio, 2=Perfeccionamiento): ");
            nivel = sc.nextInt();

            System.out.print("Idioma (0=Ingles, 1=Frances, 2=Aleman, 3=Ruso): ");
            idioma = sc.nextInt();
            alumnos[nivel][idioma]++;

            System.out.println();
        }
        System.out.println("----- Matriz de alumnos por nivel e idioma -----");

        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 4; j++){
                System.out.print(alumnos[i][j] + "  ");
            }
            System.out.println();
        }

    }
}
