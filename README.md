# Proyecto-emergencias-hospitalarias
Proyecto académico de escritorio para gestionar pacientes por nivel de urgencia, historiales y recetas médicas. Implementación de colas, listas enlazadas, pilas y un árbol binario de búsqueda, con reportes operativos y persistencia en archivos de texto.

## Cómo funciona
El sistema simula el flujo de atención en una sala de emergencias mediante un menú de escritorio en Java Swing.

| Etapa | Qué hace el sistema | Implementación |
| --- | --- | --- |
| Registro y espera | Registra al paciente, valida que su ID sea único y lo agrega a la cola de urgencia alta, media o baja. | `GestorPaciente` y tres instancias de `ColaPaciente`. |
| Atención | Selecciona al siguiente paciente por urgencia y lo mueve a la lista de pacientes en atención. | Colas FIFO y una lista enlazada en `ListaAtencion`. |
| Historial | Al finalizar la atención, agrega el registro al historial y permite buscar al paciente por ID o listar los registros en orden. | `HistorialPaciente` y `ArbolHistorialClinico`, un árbol binario de búsqueda. |
| Farmacia | Registra recetas para pacientes existentes. La receta pendiente más reciente se entrega primero. | `Farmacia` y `Pilareceta`, una pila LIFO. |
| Reportes | Muestra pacientes atendidos y pendientes por urgencia, el paciente con mayor espera y el medicamento más entregado. | `ReportesGenerales` consulta las colas, el historial y los datos de farmacia. |

Al salir con la opción **12**, el programa guarda las colas, los pacientes en atención, el historial, las recetas pendientes y los totales de medicamentos entregados en `sistema.txt`. Al volver a abrirlo, recupera los registros y reconstruye el árbol del historial.

## Cómo ejecutarlo
**Requisitos:** Java 21 y un entorno gráfico para mostrar las ventanas de Swing.

1. Descargá  y descomprimilo.
2. Abrí una terminal dentro de la carpeta `EST_Datos_ProyectoAv1_Emergencias`.
3. Ejecutá:

   ```bash
   java -jar dist/EST_Datos_ProyectoAv1_Emergencias.jar
   ```

También puede abrirse la carpeta como proyecto en Apache NetBeans, seleccionar JDK 21 y usar **Run Project**.

### Recorrido de prueba

En una sesión con las colas vacías, registrá primero un paciente ficticio de urgencia **Baja** y después otro de urgencia **Alta** con la opción **1**. Elegí **3** para comprobar que el de urgencia alta pasa primero a atención. Luego usá **4** para finalizar su atención y **10 → 2** para buscarlo por ID en el historial clínico.
