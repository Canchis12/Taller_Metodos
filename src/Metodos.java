import java.util.Scanner;
public class Metodos {
    public static boolean validarPeso(double peso) {
        return peso > 0 && peso <= 50;
    }

    public static double calcularTarifaBase(double peso) {
        if ((peso >= 0) && (peso <= 1)) {
            return 5;
        }
        else if((peso > 1) && (peso <= 5)){
            return 10;
        }
        else if((peso > 5) && (peso <= 20)){
            return 20;
        }
        else if((peso > 20) && (peso <= 50)){
            return 50;
        }
        return peso;
    }
    public static int calcularRecargoDistancia(int km) {
        if (km <= 10) {
            return 0;
        }
        else if ((km > 10) && (km<=50)){
            return 5;
        }
        else if(km>50 && km<=200){
            return 15;
        }
        else if(km>200)
        {
            return 30;
        }
        return km;
    }
    public static int calcularRecargoTipo(String tipo){
        if(tipo.equals("normal")){
            return 0;
        }
        else if (tipo.equals("express")) {
            return 15;
        }
        else if (tipo.equals("prioritario")) {
            return 30;
        }
        return -1;
    }
    public static String generarResumen(double tarifaBase, double rDistancia,
                                        double rTipo) {

        double total = tarifaBase + rDistancia + rTipo;

        // Generar línea separadora
        String linea = "";
        for (int i = 0; i < 30; i++) {
            linea += "-";
        }

        String resumen = linea + "\n" +
                "Tarifa base: $" + tarifaBase + "\n" +
                "Recargo distancia: $" + rDistancia + "\n" +
                "Recargo tipo envío: $" + rTipo + "\n" +
                "TOTAL FINAL: $" + total + "\n" +
                linea;

        return resumen;
    }


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double peso;
        int distancia;
        String tipo;


        do {
            System.out.print("Ingrese el peso del paquete (kg): ");
            peso = sc.nextDouble();

            if (!validarPeso(peso)) {
                System.out.println(" Peso inválido. Debe ser > 0 y ≤ 50.");
            }
        } while (!validarPeso(peso));


        System.out.print("Ingrese la distancia (km): ");
        distancia = sc.nextInt();


        double recargoTipo;
        sc.nextLine();

        do {
            System.out.print("Tipo de envío (normal / express / prioritario): ");
            tipo = sc.nextLine().toLowerCase();

            recargoTipo = calcularRecargoTipo(tipo);

            if (recargoTipo == -1) {
                System.out.println(" Tipo inválido. Intente de nuevo.");
            }

        } while (recargoTipo == -1);


        double tarifaBase = calcularTarifaBase(peso);
        double recargoDistancia = calcularRecargoDistancia(distancia);


        String resumen = generarResumen(tarifaBase, recargoDistancia, recargoTipo);
        System.out.println(resumen);

        sc.close();
    }

}
