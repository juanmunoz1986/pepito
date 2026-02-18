/*
 * SalariosServer.java
 * --------------------
 * SERVIDOR RMI: proceso que inicia el registro RMI y publica el objeto remoto
 * para que los clientes puedan buscarlo por nombre ("Salarios") e invocar sus métodos.
 *
 * Flujo:
 * 1) Crear el registro RMI en el puerto 1099 (donde los clientes harán lookup).
 * 2) Instanciar la implementación del servicio (SalariosImplement).
 * 3) Registrar el objeto con el nombre "Salarios" (rebind reemplaza si ya existía).
 * 4) El main termina pero el proceso debe seguir vivo para atender llamadas;
 *    en la práctica el programa queda esperando porque el Registry mantiene el proceso.
 *
 * Importante: hay que ejecutar este programa ANTES que el cliente, y no cerrar
 * esta ventana mientras se use el cliente. Si otro programa usa el puerto 1099
 * (por ejemplo RMICalc), cerrarlo antes de iniciar este servidor.
 */

package Server;

import Implement.SalariosImplement;   // La implementación real del servicio: la clase que contiene la lógica del servicio (llenarMatrizSalarios, getTotalPorEmpleado, etc.)
import java.rmi.RemoteException;       // Excepción que puede lanzar createRegistry o el constructor de la implementación remota
import java.rmi.registry.LocateRegistry; // Método createRegistry(puerto) para crear el registro RMI donde se publican los objetos
import java.rmi.registry.Registry;      // Interfaz del registro: rebind(nombre, objeto) para publicar el servicio con un nombre

/**
 * Servidor RMI que publica el servicio de matriz de salarios en el registro.
 */
public class SalariosServer {

    public static void main(String[] args) throws RemoteException {
        /* Crear el registro RMI en el puerto por defecto 1099. Los clientes conectarán aquí. */
        Registry reg = LocateRegistry.createRegistry(1099);

        /* Crear el objeto remoto (la "calculadora" de salarios) que vivirá en este proceso. */
        SalariosImplement implement = new SalariosImplement();

        /* Publicar el objeto con el nombre "Salarios". El cliente usará: rmi://localhost:1099/Salarios */
        reg.rebind("Salarios", implement);

        System.out.println("Servidor Salarios iniciado en puerto 1099.");
    }
}
