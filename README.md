# 🏥 Hospital Emergency Management System

An academic desktop application developed in Java Swing that simulates emergency department operations, including patient registration, priority-based care, medical record management, pharmacy operations, and operational reporting.

## 🛠️ Technologies and Data Structures

- Java 21
- Java Swing
- Apache NetBeans
- Object-Oriented Programming (OOP)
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
| Pharmacy | Registers and manages patient prescriptions using a last-in, first-out approach. | `Farmacia` and `Pilareceta` |
| Operational Reports | Displays patient statistics by urgency, the longest-waiting patient, and the most frequently dispensed medication. | `ReportesGenerales` |

## Project Structure

```text
Hospital-Emergency-Management-System/
├── dist/
│   ├── EST_Datos_ProyectoAv1_Emergencias.jar
│   └── README.TXT
├── nbproject/
├── src/
│   └── est_datos_proyectoav1_emergencias/
├── build.xml
├── manifest.mf
├── colas.txt
├── historial.txt
├── sistema.txt
├── .gitignore
└── README.md
```

## Data Persistence

When exiting through option 12, the application saves patient queues, patients receiving care, medical records, pending prescriptions, and medication statistics to `sistema.txt`.

Upon restarting, the application restores the saved data and reconstructs the medical records binary search tree.

## 🚀 Getting Started

### Requirements

- Java 21
- A graphical desktop environment
- Apache NetBeans (optional, for development)

### Option 1: Download and Run

1. [Download the complete project as a ZIP file](https://github.com/AlejandroBaula98/Hospital-Emergency-Management-System/archive/refs/heads/main.zip).
2. Extract the downloaded file.
3. Open a terminal inside the extracted project directory.

   On Windows, open the project folder in File Explorer,
   type `cmd` in the address bar, and press Enter.

4. Run the following command:

```bash
java -jar dist/EST_Datos_ProyectoAv1_Emergencias.jar
```

The graphical interface will launch automatically.
NetBeans is not required to run the executable.

### Option 2: Clone the Repository

```bash
git clone https://github.com/AlejandroBaula98/Hospital-Emergency-Management-System.git
cd Hospital-Emergency-Management-System
java -jar dist/EST_Datos_ProyectoAv1_Emergencias.jar
```

### Option 3: Run from Apache NetBeans

1. Open Apache NetBeans.
2. Select **File > Open Project**.
3. Select the project directory.
4. Make sure JDK 21 is configured.
5. Click **Run Project**.

Main class: `est_datos_proyectoav1_emergencias.Main`

## Testing the Application

1. Starting with empty patient queues, register two fictional
   patients using option 1, beginning with a low-priority
   patient followed by a high-priority patient.
2. Select option 3 and verify that the high-priority patient
   receives care first.
3. Select option 4 to complete the patient's care.
4. Navigate to the medical records module (option 10) and
   search for the patient by ID (option 2).
5. Exit using option 12 to save the system data.
6. Restart the application and verify that the saved
   information is restored.

## Project Objective

Demonstrate the practical implementation of fundamental
data structures, object-oriented programming, priority-based
processing, graphical user interfaces, and persistent data
management within a simulated healthcare environment.

## Language

The project documentation is written in English.
The original application interface and source code
identifiers are in Spanish.

## Project Status

The source code compiles successfully with Java 21,
and the executable has been verified to launch directly
from the downloaded repository.
