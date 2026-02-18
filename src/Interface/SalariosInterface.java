/*
 * SalariosInterface.java
 * ----------------------
 * CONTRATO REMOTO del servicio de matriz de salarios.
 * Esta interfaz define qué métodos puede invocar el cliente sobre el objeto
 * que vive en el servidor. En RMI, el cliente solo conoce esta interfaz;
 * la implementación real (SalariosImplement) permanece en el servidor.
 *
 * Requisito RMI: debe extender java.rmi.Remote y todos los métodos
 * deben declarar throws RemoteException (por posibles fallos de red o servidor).
 */

package Interface;

import java.rmi.Remote;        // Marcador: toda interfaz remota debe extender Remote para que RMI la trate como contrato remoto
import java.rmi.RemoteException; // Los métodos remotos deben declarar esta excepción (fallos de red o en el servidor)

/**
 * Interfaz remota para el servicio de matriz de salarios.
 * Permite llenar la matriz con valores aleatorios e informar totales por empleado,
 * promedios por mes y total de la matriz.
 */
public interface SalariosInterface extends Remote {

    /**
     * Crea y llena la matriz de salarios (numEmpleados x numMeses) con números aleatorios
     * y calcula total por empleado, promedio por mes y total matriz.
     * Se ejecuta en el servidor; el cliente solo envía las dimensiones.
     *
     * @param numEmpleados cantidad de filas (empleados)
     * @param numMeses     cantidad de columnas (meses)
     */
    void llenarMatrizSalarios(int numEmpleados, int numMeses) throws RemoteException;

    /**
     * Devuelve el total pagado a cada empleado (suma de su fila en la matriz).
     * Array de longitud numEmpleados; índice i = empleado i+1.
     */
    double[] getTotalPorEmpleado() throws RemoteException;

    /**
     * Devuelve el promedio de salarios de cada mes (promedio por columna).
     * Array de longitud numMeses; índice j = mes j+1.
     */
    double[] getPromedioPorMes() throws RemoteException;

    /**
     * Devuelve la suma de todos los salarios de la matriz (total general pagado).
     */
    double getTotalMatriz() throws RemoteException;
}
