/*
 * SalariosClient.java
 * --------------------
 * CLIENTE RMI: programa que el usuario ejecuta para usar el servicio de salarios.
 * No contiene la lógica de la matriz; solo pide datos al usuario, se conecta al
 * servidor por RMI, invoca los métodos remotos y muestra los resultados.
 *
 * Flujo:
 * 1) Pedir por consola el número de empleados y el número de meses.
 * 2) Buscar el objeto remoto "Salarios" en rmi://localhost:1099 (lookup).
 * 3) Llamar llenarMatrizSalarios(n, m) en el servidor (la matriz se llena allí).
 * 4) Llamar getTotalPorEmpleado(), getPromedioPorMes() y getTotalMatriz() para obtener resultados.
 * 5) Mostrar en consola los totales por empleado, promedios por mes y total matriz.
 *
 * Las excepciones RemoteException, NotBoundException y MalformedURLException indican
 * fallos de conexión (servidor apagado, URL incorrecta, etc.).
 */

package Client;

import Interface.SalariosInterface;   // Interfaz remota que define los métodos que invocamos en el servidor (llenarMatrizSalarios, getTotalPorEmpleado, etc.)
import java.io.BufferedReader;        // Lee texto de una entrada (en nuestro caso, la consola) línea por línea
import java.io.InputStreamReader;     // Convierte el flujo de bytes de System.in en caracteres para BufferedReader
import java.rmi.Naming;                // Permite hacer lookup del objeto remoto por URL (ej. "rmi://localhost:1099/Salarios")
import java.rmi.NotBoundException;    // Se lanza cuando el nombre buscado no está registrado en el Registry (servidor apagado o nombre incorrecto)
import java.net.MalformedURLException;// Se lanza cuando la URL de RMI está mal formada (ej. typo en "rmi://...")
import java.rmi.RemoteException;       // Se lanza cuando falla una llamada remota (red, servidor caído, error en el servidor)

/**
 * Cliente que captura número de empleados y meses, invoca el servicio remoto
 * y muestra total por empleado, promedio por mes y total de la matriz.
 */
public class SalariosClient {

    public static void main(String[] args) {
        /* Lectura desde teclado para capturar los datos que pide la actividad. */
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        try {
            /* --- Bloque 1: Capturar número de empleados y de meses (entrada del cliente) --- */
            System.out.print("Número de empleados: ");
            int numEmpleados = Integer.parseInt(br.readLine().trim());
            System.out.print("Número de meses: ");
            int numMeses = Integer.parseInt(br.readLine().trim());

            if (numEmpleados <= 0 || numMeses <= 0) {
                System.err.println("Empleados y meses deben ser positivos.");
                return;
            }

            /* --- Bloque 2: Conectar con el servidor RMI (lookup del objeto "Salarios") --- */
            SalariosInterface servicio = (SalariosInterface) Naming.lookup("rmi://localhost:1099/Salarios");

            /* --- Bloque 3: Invocar métodos remotos (la ejecución ocurre en el servidor) --- */
            servicio.llenarMatrizSalarios(numEmpleados, numMeses);
            double[] totalPorEmpleado = servicio.getTotalPorEmpleado();
            double[] promedioPorMes = servicio.getPromedioPorMes();
            double totalMatriz = servicio.getTotalMatriz();

            /* --- Bloque 4: Mostrar resultados al usuario --- */
            System.out.println("\n--- Resultados ---");
            for (int i = 0; i < totalPorEmpleado.length; i++) {
                System.out.printf("Empleado %d: total pagado = %.2f%n", i + 1, totalPorEmpleado[i]);
            }
            System.out.println();
            for (int j = 0; j < promedioPorMes.length; j++) {
                System.out.printf("Mes %d: promedio de salarios = %.2f%n", j + 1, promedioPorMes[j]);
            }
            System.out.printf("%nTotal pagado en la matriz: %.2f%n", totalMatriz);

        } catch (NumberFormatException e) {
            /* El usuario ingresó texto o un número no válido al pedir empleados o meses. */
            System.err.println("Entrada inválida: debe ingresar números enteros.");
        } catch (NotBoundException | MalformedURLException | RemoteException e) {
            /* Servidor no disponible, URL incorrecta o fallo en la llamada remota. */
            System.err.println("Error al conectar con el servidor: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            /* Cualquier otro error (por ejemplo IOException al leer de consola). */
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
