# Hospital Emergency Management System

An academic desktop application developed in Java Swing that 
simulates emergency department operations, from patient 
registration and priority-based care to medical record 
management, pharmacy operations, and operational reporting.

## Technologies and Data Structures

- Java 21
- Java Swing
- Apache NetBeans
- FIFO Queues
- Linked Lists
- LIFO Stacks
- Binary Search Trees (BST)
- File-Based Data Persistence

## System Functionality

| Module | Description | Implementation |
|---|---|---|
| Patient Registration | Registers patients, validates unique IDs, and assigns them to high, medium, or low-priority queues. | `GestorPaciente` and `ColaPaciente` |
| Patient Care | Prioritizes patients by urgency while maintaining their arrival order within each priority level. | FIFO queues and `ListaAtencion` |
| Medical Records | Stores completed patient records and supports ID-based searches and ordered record retrieval. | `HistorialPaciente` and `ArbolHistorialClinico` |
| Pharmacy | Manages patient prescriptions using a last-in, first-out approach. | `Farmacia` and `Pilareceta` |
| Operational Reports | Displays patient statistics by urgency, the longest-waiting patient, and the most frequently dispensed medication. | `ReportesGenerales` |

## Data Persistence

When exiting through option 12, the application saves patient 
queues, patients receiving care, medical records, pending 
prescriptions, and medication statistics to `sistema.txt`.

Upon restarting, the application restores the saved data and 
reconstructs the medical records binary search tree.

## Getting Started

### Requirements

- Java 21
- A graphical desktop environment

### Running the Application

1. Download and extract `EST_Datos_Proyecto_Emergencias.rar`.
2. Open a terminal inside the 
   `EST_Datos_ProyectoAv1_Emergencias` directory.
3. Run the following command:

```bash
java -jar dist/EST_Datos_ProyectoAv1_Emergencias.jar
```

Alternatively, open the project in Apache NetBeans, select 
JDK 21, and click **Run Project**.

Main class: `est_datos_proyectoav1_emergencias.Main`

## Testing the Application

1. Register two fictional patients using option 1, starting 
   with a low-priority patient followed by a high-priority 
   patient.
2. Select option 3 and verify that the high-priority patient 
   receives care first.
3. Select option 4 to complete the patient's care.
4. Navigate to the medical records module (option 10) and 
   search for the patient by ID (option 2).

## Project Objective

Demonstrate the practical implementation of fundamental 
data structures, object-oriented programming, priority-based 
processing, graphical user interfaces, and persistent data 
management within a simulated healthcare environment.
