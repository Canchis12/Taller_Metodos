import java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double peso;
        int distancia;
        String tipo;


        do {
            System.out.print("Ingrese el peso del paquete (kg): ");
            peso = sc.nextDouble();

            if (!Metodos.validarPeso(peso)) {
                System.out.println(" Peso inválido. Debe ser > 0 y ≤ 50.");
            }
        } while (!Metodos.validarPeso(peso));

        // 2. Pedir distancia (cualquier entero positivo)
        System.out.print("Ingrese la distancia (km): ");
        distancia = sc.nextInt();

        // 3. Pedir tipo de envío
        double recargoTipo;
        sc.nextLine(); // limpiar buffer

        do {
            System.out.print("Tipo de envío (normal / express / prioritario): ");
            tipo = sc.nextLine().toLowerCase();

            recargoTipo = Metodos.calcularRecargoTipo(tipo);

            if (recargoTipo == -1) {
                System.out.println(" Tipo inválido. Intente de nuevo.");
            }

        } while (recargoTipo == -1);

        // 4. Llamar a cálculos
        double tarifaBase = Metodos.calcularTarifaBase(peso);
        double recargoDistancia = Metodos.calcularRecargoDistancia(distancia);

        // 5. Generar e imprimir resumen
        String resumen = Metodos.generarResumen(tarifaBase, recargoDistancia, recargoTipo);
        System.out.println(resumen);

        sc.close();
    }
}