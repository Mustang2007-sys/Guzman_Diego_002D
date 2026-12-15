Sistema de Gestión de Descubrimientos Astronómicos - Observatorio Astronómico Atacama Sur (OAAS)

Estudiante: Diego Guzmán
Sección: 002D
Asignatura: Desarrollo Orientado a Objetos (DSY1102)

Descripción del Proyecto

Aplicación de escritorio desarrollada en Java 21 con interfaz gráfica en JavaFX y persistencia en MySQL, diseñada para registrar, clasificar, actualizar y gestionar hallazgos astronómicos (Estrellas, Planetas y Galaxias) asignados a los investigadores del observatorio.

Arquitectura y Características Principales

• Programación Orientada a Objetos: Jerarquía basada en la clase abstracta Descubrimiento y las subclases Estrella, Planeta y Galaxia, aplicando encapsulamiento, herencia y polimorfismo para el cálculo automático de distancias en años luz
• Arquitectura en Capas: Separación estricta entre interfaz (FXML / Controller), reglas de negocio (Repository), acceso a datos (DAO con PreparedStatement y transacciones SQL) y base de datos relacional (MySQL)
• Reglas de Negocio Implementadas: Validación de formato de código (XXX-000), rangos astronómicos, límite máximo de 15 descubrimientos por empleado y tope de 50 registros activos por tipo de cuerpo celeste.

Instrucciones de Ejecución

1. Iniciar los servicios de Apache y MySQL en XAMPP
2. Crear la base de datos observatorio_oaas en phpMyAdmin e importar el archivo observatorio_oaas.sql
3. Abrir el proyecto en IntelliJ IDEA, recargar las dependencias de Maven (pom.xml) y ejecutar la clase Main.java (o el comando mvn clean javafx:run)
## Archivos Adjuntos

repositorio incluye el script 

observatorio_oaas.sql y el diseño MER (DiegoG.dmd)
