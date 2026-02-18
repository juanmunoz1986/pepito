# Servicio RMI: Matriz de Salarios

## Resumen

Este proyecto implementa un servicio Java RMI que permite generar y consultar una matriz de salarios. El servidor rellena una matriz con valores aleatorios y expone métodos remotos para obtener: el total por empleado, el promedio por mes y el total de toda la matriz.

El objetivo de este README es dar una explicación didáctica del proyecto, incluir el diagrama de clases y mostrar cómo compilar y ejecutar el sistema cliente/servidor.

## Estructura del proyecto

- `src/Interface/SalariosInterface.java`  — Interfaz remota (contrato RMI).
- `src/Implement/SalariosImplement.java` — Implementación del servicio (extiende `UnicastRemoteObject`).
- `src/Server/SalariosServer.java`       — Clase que crea el servicio y lo registra en el `Registry`.
- `src/Client/SalariosClient.java`       — Cliente que busca el servicio y consume sus métodos.
- `DIAGRAMA_CLASES.md`                   — Diagrama UML y explicación (documento).

## Tecnologías

- Java (RMI)
- Java RMI Registry (puerto 1099)

## Diagrama de clases

El diagrama de clases se incluye a continuación (formato Mermaid):

```mermaid
classDiagram
    direction TB
    class SalariosInterface {
        <<interface>>
        <<Remote>>
        +llenarMatrizSalarios(numEmpleados int, numMeses int) void
        +getTotalPorEmpleado() double[]
        +getPromedioPorMes() double[]
        +getTotalMatriz() double
    }
    class SalariosImplement {
        -matrizSalarios double[][]
        -totalPorEmpleado double[]
        -promedioPorMes double[]
        -totalMatriz double
        +SalariosImplement()
        +llenarMatrizSalarios(numEmpleados int, numMeses int) void
        +getTotalPorEmpleado() double[]
        +getPromedioPorMes() double[]
        +getTotalMatriz() double
    }
    class SalariosServer {
        +main(args String[])
    }
    class SalariosClient {
        +main(args String[])
    }
    class UnicastRemoteObject {
        <<Java RMI>>
    }
    class Registry {
        <<RMI Registry :1099>>
    }
    UnicastRemoteObject <|-- SalariosImplement
    SalariosInterface <|.. SalariosImplement
    SalariosServer ..> Registry : crea y usa
    SalariosServer ..> SalariosImplement : crea y registra
    SalariosClient ..> SalariosInterface : usa via stub
    SalariosClient ..> Registry : lookup
```

## Explicación didáctica (clases y flujo)

- `SalariosInterface`:
  - Interfaz remota que declara el contrato del servicio.
  - Sus métodos son invocados por el cliente a través del stub RMI.

- `SalariosImplement`:
  - Implementa `SalariosInterface` y extiende `UnicastRemoteObject` para ser exportable por RMI.
  - Mantiene internamente:
    - `matrizSalarios` (double[][]): matriz empleados x meses.
    - `totalPorEmpleado` (double[]): suma de salarios por empleado (fila).
    - `promedioPorMes` (double[]): promedio por columna (mes).
    - `totalMatriz` (double): suma total de todos los salarios.
  - Métodos clave:
    - `llenarMatrizSalarios(nEmp, nMeses)`: genera valores aleatorios para la matriz y actualiza los arrays de resumen.
    - `getTotalPorEmpleado()`, `getPromedioPorMes()`, `getTotalMatriz()`: getters remotos para que el cliente consulte los resultados.

- `SalariosServer`:
  - Inicializa el `Registry` (puerto 1099), crea una instancia de `SalariosImplement` y la registra con un nombre (por ejemplo, "Salarios").
  - No realiza cálculos; solo publica el servicio para que los clientes lo consuman.

- `SalariosClient`:
  - Pide al usuario el número de empleados y meses por consola.
  - Realiza un `Naming.lookup("rmi://localhost:1099/Salarios")` para obtener el stub y lanza `llenarMatrizSalarios`.
  - Llama a los getters remotos y muestra los resultados al usuario.

Flujo de ejecución (resumido):
1. Arranca el `rmiregistry` o el registro RMI en el puerto 1099.
2. Ejecuta `SalariosServer` para crear e publicar la implementación.
3. Ejecuta `SalariosClient`, que hace `lookup`, llama a `llenarMatrizSalarios` y solicita los resúmenes.

## Ejemplo de salida esperada

- Total por empleado: `[2345.5, 1900.0, 2103.2, ...]`
- Promedio por mes: `[523.1, 498.4, 547.0, ...]`
- Total matriz: `12345.60`

Los valores son ilustrativos; los reales dependerán de la generación aleatoria.

## Compilar y ejecutar (pasos)

1. Compilar las clases (desde la raíz del proyecto):

```bash
mkdir -p bin
javac -d bin src/Interface/*.java src/Implement/*.java src/Server/*.java src/Client/*.java
```

2. Iniciar el `rmiregistry` apuntando al `bin` (desde la raíz del proyecto):

```bash
cd bin
rmiregistry 1099 &
cd ..
```

3. Iniciar el servidor (en otro terminal):

```bash
java -cp bin Server.SalariosServer
```

4. Ejecutar el cliente (en otro terminal):

```bash
java -cp bin Client.SalariosClient
```

Nota: si `rmiregistry` no se encuentra en el `PATH`, puede ser necesario usar la ruta completa del JDK o ejecutar desde un JDK instalado.

## Consideraciones pedagógicas y extensión

- Separación clara de responsabilidades: la interfaz define el contrato, la implementación contiene la lógica y el servidor solo publica.
- RMI simplifica la llamada a métodos remotos pero requiere cuidado con serialización y excepciones (`RemoteException`).
- Extensiones posibles:
  - Persistir la matriz en fichero o base de datos.
  - Añadir métodos para actualizar celdas concretas.
  - Autenticación/seguridad para el acceso remoto.

---

Si quieres, puedo:
- Añadir ejemplos de código en las clases concretas.
- Crear scripts de automatización para compilar y ejecutar.
- Ejecutar una prueba local aquí en el contenedor para verificar pasos.
