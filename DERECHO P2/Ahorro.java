public class Ahorro {
    public static void main(String[] args) {
        double ahorro = 0;
        double deposito = 500;
        for(int mes = 1; mes <= 12; mes++){
            ahorro = ahorro + deposito;
            ahorro = ahorro + (ahorro * 0.09);
            System.out.println("Mes " + mes + " ahorro acumulado: $" + ahorro);
        }
        System.out.println("Total final ahorrado: $" + ahorro);
    }
}
