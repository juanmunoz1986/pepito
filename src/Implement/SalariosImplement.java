/*
 * SalariosImplement.java
 * -----------------------
 * IMPLEMENTACIÓN del servicio de matriz de salarios. Esta clase vive en el servidor:
 * aquí se crea la matriz, se rellenan los salarios aleatorios y se calculan
 * totales y promedios. El cliente invoca estos métodos por RMI y recibe
 * solo los resultados (arrays y total), no la matriz completa.
 *
 * Herencia: UnicastRemoteObject permite que la JVM exporte este objeto para
 * recibir llamadas remotas. La interfaz SalariosInterface define el contrato.
 */

package Implement;

import Interface.SalariosInterface;     // Contrato que implementamos: métodos que el cliente puede invocar remotamente
import java.rmi.RemoteException;       // Excepción que deben declarar los métodos remotos (fallos de red o al exportar el objeto)
import java.rmi.server.UnicastRemoteObject; // Clase base que permite exportar este objeto para recibir llamadas RMI desde el cliente
import java.util.Random;               // Generador de números aleatorios para llenar la matriz de salarios

/**
 * Implementación del servicio de matriz de salarios.
 * Mantiene la matriz y los arrays calculados en el servidor.
 */
public class SalariosImplement extends UnicastRemoteObject implements SalariosInterface {

    /* Matriz [empleado][mes]: cada fila es un empleado, cada columna un mes. */
    private double[][] matrizSalarios;
    /* Total pagado a cada empleado (suma de su fila). Longitud = numEmpleados. */
    private double[] totalPorEmpleado;
    /* Promedio de salarios en cada mes (promedio por columna). Longitud = numMeses. */
    private double[] promedioPorMes;
    /* Suma de todos los valores de la matriz. */
    private double totalMatriz;

    /**
     * Constructor por defecto. Debe declarar RemoteException porque
     * UnicastRemoteObject exporta el objeto al construirse (abre un puerto en el servidor).
     */
    public SalariosImplement() throws RemoteException {
        super(); // Llama al constructor de UnicastRemoteObject para exportar este objeto
    }

    /**
     * Llena la matriz de salarios con números aleatorios y calcula todos los totales y promedios.
     * Este método se ejecuta en el servidor cuando el cliente lo invoca.
     *
     * Pasos:
     * 1) Validar parámetros (deben ser positivos).
     * 2) Crear matriz [numEmpleados][numMeses] y rellenarla con valores entre 1000 y 5000.
     * 3) Calcular total por empleado (suma de cada fila).
     * 4) Calcular promedio por mes (promedio de cada columna).
     * 5) Calcular total de toda la matriz.
     */
    @Override
    public void llenarMatrizSalarios(int numEmpleados, int numMeses) throws RemoteException {
        /* Validación: evita matrices vacías o dimensiones inválidas. */
        if (numEmpleados <= 0 || numMeses <= 0) {
            throw new RemoteException("Número de empleados y meses deben ser positivos.");
        }

        /* --- Bloque 1: Crear y llenar la matriz con salarios aleatorios --- */
        matrizSalarios = new double[numEmpleados][numMeses];
        Random r = new Random();
        /* Rango de salarios: 1000 a 5000 (1000 + valor en [0, 4000)). */
        for (int i = 0; i < numEmpleados; i++) {
            for (int j = 0; j < numMeses; j++) {
                matrizSalarios[i][j] = 1000 + r.nextDouble() * 4000;
            }
        }

        /* --- Bloque 2: Total por empleado (suma por fila) --- */
        totalPorEmpleado = new double[numEmpleados];
        for (int i = 0; i < numEmpleados; i++) {
            double suma = 0;
            for (int j = 0; j < numMeses; j++) {
                suma += matrizSalarios[i][j];
            }
            totalPorEmpleado[i] = suma;
        }

        /* --- Bloque 3: Promedio por mes (promedio por columna) --- */
        promedioPorMes = new double[numMeses];
        for (int j = 0; j < numMeses; j++) {
            double suma = 0;
            for (int i = 0; i < numEmpleados; i++) {
                suma += matrizSalarios[i][j];
            }
            if (numEmpleados > 0) {
                promedioPorMes[j] = suma / numEmpleados;
            } else {
                promedioPorMes[j] = 0;
            }
        }

        /* --- Bloque 4: Total pagado en toda la matriz --- */
        totalMatriz = 0;
        for (int i = 0; i < numEmpleados; i++) {
            for (int j = 0; j < numMeses; j++) {
                totalMatriz += matrizSalarios[i][j];
            }
        }
    }

    /**
     * Devuelve el array con el total pagado a cada empleado.
     * Si aún no se ha llamado a llenarMatrizSalarios, retorna array vacío para evitar null.
     */
    @Override
    public double[] getTotalPorEmpleado() throws RemoteException {
        if (totalPorEmpleado == null) {
            return new double[0];
        }
        return totalPorEmpleado;
    }

    /**
     * Devuelve el array con el promedio de salarios de cada mes.
     * Si aún no se ha llamado a llenarMatrizSalarios, retorna array vacío.
     */
    @Override
    public double[] getPromedioPorMes() throws RemoteException {
        if (promedioPorMes == null) {
            return new double[0];
        }
        return promedioPorMes;
    }

    /**
     * Devuelve la suma total de todos los salarios de la matriz.
     * Si no se ha llenado la matriz, totalMatriz queda en 0.
     */
    @Override
    public double getTotalMatriz() throws RemoteException {
        return totalMatriz;
    }
}
