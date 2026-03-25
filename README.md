# 🎓 Registro de Alumnos - Sistema de Gestión Escolar

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Swing](https://img.shields.io/badge/Java_Swing-007396?style=for-the-badge&logo=java&logoColor=white)
![JUnit](https://img.shields.io/badge/JUnit5-25A162?style=for-the-badge&logo=junit5&logoColor=white)

Aplicación de escritorio desarrollada en Java para la gestión eficiente del registro de alumnos de un instituto. El programa permite realizar operaciones CRUD (Crear, Leer, Buscar y Eliminar) persistiendo los datos de forma local.

---

## ✨ Funcionalidades Principales

* ➕ **Agregar Alumno:** Permite registrar nuevos alumnos con sus datos completos (Nombre, Apellido, Edad, Curso, DNI). Incluye validación de seguridad para evitar DNIs duplicados.
* 📋 **Mostrar Todos:** Visualización completa de todos los alumnos registrados en el sistema.
* 🔍 **Buscar por DNI:** Motor de búsqueda exacto para encontrar la ficha de un alumno mediante su documento de identidad.
* 🗑️ **Eliminar por DNI:** Borrado seguro de registros con actualización automática de la base de datos.

---

## 🏗️ Arquitectura del Proyecto (Patrón MVC)

El proyecto está estructurado siguiendo el patrón de diseño **Modelo-Vista-Controlador (MVC)**, garantizando un código limpio, modular y escalable:

* **Modelo (`Alumno.java`):** Define la estructura de datos y las propiedades de la entidad.
* **Vista (`RegistroAlumnos.java` y `JDialogs`):** Interfaz gráfica de usuario (GUI) amigable construida con **Java Swing**. Utiliza ventanas modales (`JDialog`) para aislar los procesos y mejorar la experiencia de usuario.
* **Controlador (`GestorAlumnos.java`):** Centraliza la lógica de negocio. Se encarga de la escritura y lectura de archivos mediante flujos de datos (`BufferedReader`, `BufferedWriter`, `FileReader`, `FileWriter`).

---

## 🗄️ Persistencia de Datos

El sistema no requiere de un motor de base de datos externo. Utiliza persistencia local basada en archivos de texto plano (`registro.txt`), aplicando procesamiento mediante **Streams** y **Buffers** para una lectura y escritura óptima en disco. Implementa la gestión de archivos temporales para las operaciones de borrado.

---

## 🧪 Testing y Calidad del Software

El proyecto incluye pruebas unitarias automáticas desarrolladas con **JUnit** (`GestorAlumnosTest.java`). Se ha diseñado un circuito de pruebas completo que valida:
1. Inserción correcta de entidades.
2. Comprobación de integridad de datos en búsquedas.
3. Eliminación exitosa y verificación de inexistencia post-borrado.

---

## 🚀 Cómo ejecutar el proyecto

1. Clona este repositorio en tu máquina local.
2. Abre el proyecto utilizando un IDE compatible (Apache NetBeans, IntelliJ IDEA, Eclipse).
3. Localiza el paquete `Main` y ejecuta el archivo `Main.java` (Run File).
4. *Nota: El archivo `registro.txt` se generará automáticamente en la raíz del proyecto al guardar el primer alumno.*

---
*Desarrollado por [neeeil07](https://github.com/neeeil07)*
