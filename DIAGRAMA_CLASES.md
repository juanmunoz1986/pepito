# Diagrama de clases - Servicio RMI Matriz de Salarios

## Descripción

Este documento describe la estructura de clases del servicio RMI que permite llenar una matriz de salarios con números aleatorios e informar al cliente el total por empleado, el promedio por mes y el total de la matriz.

## Diagrama UML de clases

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

## Explicación de relaciones

1. **SalariosInterface** (interfaz remota): Define el contrato que el cliente usa. Extiende `Remote` y declara los métodos que se invocan por RMI. El cliente solo conoce esta interfaz, no la implementación.

2. **SalariosImplement**: Implementa `SalariosInterface` y extiende `UnicastRemoteObject` para poder ser exportado por RMI. Contiene la matriz de salarios y los arrays calculados (total por empleado, promedio por mes, total matriz). La lógica de llenado y cálculo vive aquí en el servidor.

3. **SalariosServer**: Clase con `main` que crea el registro RMI en el puerto 1099, instancia `SalariosImplement` y lo registra con el nombre "Salarios". No implementa la interfaz; solo publica el servicio.

4. **SalariosClient**: Clase con `main` que captura número de empleados y meses por consola, obtiene el stub del servicio mediante `Naming.lookup("rmi://localhost:1099/Salarios")`, llama a `llenarMatrizSalarios`, luego a los getters y muestra los resultados. Usa el tipo `SalariosInterface` (el stub implementa esa interfaz).

5. **Registry**: Servicio de Java RMI que asocia nombres a referencias remotas. El servidor hace `rebind` y el cliente hace `lookup` para obtener el stub.

En conjunto forman el patrón interfaz con RMI: interfaz remota, implementación en el servidor, proceso servidor que registra y proceso cliente que consume.
