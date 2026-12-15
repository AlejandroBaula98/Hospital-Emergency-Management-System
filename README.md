# Sistema de gestión de emergencias hospitalarias

Aplicación académica de escritorio en Java Swing que simula el flujo de atención en una sala de emergencias, desde el registro del paciente hasta la consulta de su historial. También incluye un módulo de farmacia y reportes operativos.

## Cómo funciona

| Etapa | Qué hace el sistema | Implementación |
| --- | --- | --- |
| Registro y espera | Registra al paciente, valida que su ID sea único y lo asigna a la cola de urgencia alta, media o baja. | `GestorPaciente` y tres instancias de `ColaPaciente`. |
| Atención | Atiende primero la cola de mayor urgencia. Dentro de cada nivel, respeta el orden de llegada. | Colas FIFO y una lista enlazada en `ListaAtencion`. |
| Historial clínico | Al finalizar la atención, incorpora al paciente al historial y permite buscarlo por ID o listar los registros en orden. | `HistorialPaciente` y `ArbolHistorialClinico`, un árbol binario de búsqueda. |
| Farmacia | Registra recetas para pacientes existentes. La receta pendiente más reciente se entrega primero. | `Farmacia` y `Pilareceta`, una pila LIFO. |
| Reportes | Muestra pacientes atendidos y pendientes por urgencia, el paciente con mayor tiempo de espera y el medicamento más entregado. | `ReportesGenerales` consulta las colas, el historial y los datos de farmacia. |

Al salir con la opción **12**, el programa guarda las colas, los pacientes en atención, el historial, las recetas pendientes y los totales de medicamentos entregados en `sistema.txt`. Al volver a abrirlo, recupera los registros y reconstruye el árbol del historial clínico.

## Cómo ejecutarlo

**Requisitos:** Java 21 y un equipo con interfaz gráfica para mostrar las ventanas de Swing.

1. [Descargue el archivo comprimido](https://raw.githubusercontent.com/AlejandroBaula98/Proyecto-emergencias-hospitalarias/main/EST_Datos_Proyecto_Emergencias.rar) y extraiga su contenido.
2. Abra una terminal dentro de la carpeta `EST_Datos_ProyectoAv1_Emergencias`.
3. Ejecute el siguiente comando.

   ```bash
   java -jar dist/EST_Datos_ProyectoAv1_Emergencias.jar
   ```

También puede abrir la carpeta del proyecto en Apache NetBeans, seleccionar JDK 21 y usar **Run Project**. La clase principal es `est_datos_proyectoav1_emergencias.Main`.

## Recorrido de prueba

1. Con las colas vacías, use la opción **1** para registrar dos pacientes ficticios. Registre primero uno con urgencia **Baja** y luego otro con urgencia **Alta**.
2. Seleccione la opción **3** y compruebe que el paciente de urgencia **Alta** pasa primero a atención.
3. Use la opción **4** para finalizar su atención.
4. Entre en **10. Historial clínico** y seleccione **2. Buscar paciente por ID** para verificar que el registro quedó en el historial.
