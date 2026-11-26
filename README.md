# Universidad Nacional de Colombia

**Programación Orientada a Objetos 2026-2S**

## Actividad 5: Cuadros de Diálogo y Gestión de Contenidos - Valor 20%

*   **Nombre del estudiante:** Alejandro Ramos Rincón
*   **Docente:** Walter Hugo Arboleda Mazo

---

### Descripción del Repositorio

Este repositorio contiene la solución a la **Actividad 5** del curso de Programación Orientada a Objetos. Los ejercicios fueron desarrollados en el lenguaje de programación **Java** mediante **interfaz gráfica de usuario** (librería swing), aplicando barras de menús, cuadros de diálogo (`JOptionPane` y `JFileChooser`), componentes como `JComboBox`, `JRadioButton`, `JSpinner` y `JTable`, escritura de archivos de texto y administradores de diseño (`BorderLayout`, `GridLayout`, `FlowLayout` y `GridBagLayout`).

El proyecto incluye el código fuente de los siguientes ejercicios basados en el libro *Ejercicios de programación orientada a objetos con Java y UML* de Leonardo Bermón Angarita:

*   **Ejercicio 8.4:** Cuadros de diálogo (nómina de empleados de una empresa).
*   **Ejercicio 8.5:** Gestión de contenidos (ingreso y salida de huéspedes de un hotel).

### Estructura
El código fuente se encuentra en la carpeta `Codigo fuente`. Cada ejercicio está organizado en su respectivo paquete y cuenta con una clase `Main` que contiene el método `main`. Las clases del modelo tienen métodos get y set para cada atributo; las ventanas extienden `JFrame`:

| Paquete | Clases |
|---|---|
| `Ejercicio8_4` | `TipoCargo`, `TipoGenero`, `Empleado`, `ListaEmpleados`, `VentanaPrincipal`, `VentanaAgregarEmpleado`, `VentanaNomina`, `Main` |
| `Ejercicio8_5` | `Hotel`, `Habitacion`, `Huesped`, `VentanaPrincipal`, `VentanaHabitaciones`, `VentanaIngreso`, `VentanaSalida`, `Main` |

### Documentos y recursos
| Archivo / carpeta | Contenido |
|---|---|
| `Actividad5_POO.pdf` | Documento de entrega: código fuente, diagramas de clases y de casos de uso, e imágenes de la interfaz de usuario de cada ejercicio |
| `Codigo fuente/` | Código fuente de los ejercicios 8.4 y 8.5 (paquetes `Ejercicio8_4` y `Ejercicio8_5`) |
| `Diagramas/` | Diagramas de clases y de casos de uso en draw.io (`.xml`) y exportados a PNG (`.drawio.png`) |
| `Interfaz/` | Imágenes de la interfaz de usuario de cada ejercicio |

En el documento se omiten los métodos get y set, tanto en el código como en los diagramas de clases; el código fuente completo está en la carpeta `Codigo fuente`.
