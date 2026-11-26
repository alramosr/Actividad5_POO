package Ejercicio8_4;

//Importamos las clases necesarias para la interfaz gráfica, los eventos y los archivos.
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JSeparator;

//Creación de la clase VentanaPrincipal (ventana con la barra de menús para gestionar la nómina).
public class VentanaPrincipal extends JFrame implements ActionListener {

    //Sección para declaración de atributos.
    Container Contenedor; //Contenedor de los elementos gráficos.
    ListaEmpleados Empleados; //Lista de empleados de la empresa.
    JMenuBar BarraMenu; //Barra de menús de la ventana.
    JMenu MenuOpciones; //Menú de la barra de menús.
    JMenuItem ItemAgregar, ItemCalcular, ItemGuardar; //Ítems del menú.
    JLabel Instruccion; //Etiqueta con la instrucción de uso.

    //Creamos el constructor de la ventana.
    public VentanaPrincipal(){

        //Creamos la lista de empleados y los componentes gráficos de la ventana.
        Empleados = new ListaEmpleados();
        Inicio();

        //Establecemos el título, el tamaño y la posición de la ventana.
        setTitle("Nómina");
        setSize(280, 380);
        setLocationRelativeTo(null);

        //Establecemos que el botón de cerrar termina la aplicación y que el tamaño no se puede cambiar.
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    //Creamos un método para crear la ventana con sus componentes gráficos.
    private void Inicio(){

        //Obtenemos el panel de contenidos de la ventana y le quitamos el layout.
        Contenedor = getContentPane();
        Contenedor.setLayout(null);

        //Creamos la barra de menús, el menú y sus tres ítems.
        BarraMenu = new JMenuBar();
        MenuOpciones = new JMenu("Menú");
        ItemAgregar = new JMenuItem("Agregar empleado");
        ItemCalcular = new JMenuItem("Calcular nómina");
        ItemGuardar = new JMenuItem("Guardar archivo");

        //Agregamos los ítems al menú, con una línea divisoria antes de Guardar archivo.
        MenuOpciones.add(ItemAgregar);
        MenuOpciones.add(ItemCalcular);
        MenuOpciones.add(new JSeparator());
        MenuOpciones.add(ItemGuardar);

        //Agregamos el menú a la barra y la barra a la ventana.
        BarraMenu.add(MenuOpciones);
        setJMenuBar(BarraMenu);

        //Agregamos a cada ítem el oyente de eventos.
        ItemAgregar.addActionListener(this);
        ItemCalcular.addActionListener(this);
        ItemGuardar.addActionListener(this);

        //Establecemos la etiqueta con la instrucción de uso.
        Instruccion = new JLabel();
        Instruccion.setText("Seleccione una opción del menú.");
        Instruccion.setBounds(20, 20, 240, 23);
        Contenedor.add(Instruccion);
    }

    //Creamos un método que guarda el archivo Nómina.txt en la carpeta que se elija.
    private void GuardarArchivo(){

        //Creamos un selector que solo permite elegir carpetas.
        JFileChooser Selector = new JFileChooser();
        Selector.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        //Si se pulsa aceptar en el selector se crea el archivo en la carpeta elegida.
        if (Selector.showOpenDialog(this) == JFileChooser.APPROVE_OPTION){
            File Carpeta = Selector.getSelectedFile();
            File Archivo = new File(Carpeta, "Nómina.txt");

            //Escribimos en el archivo los datos de los empleados y el total de la nómina.
            try {
                BufferedWriter Escritor = new BufferedWriter(new FileWriter(Archivo));
                Escritor.write(Empleados.ConvertirTexto());
                Escritor.close();

                //Mensaje de confirmación.
                JOptionPane.showMessageDialog(this, "El archivo de la nómina Nómina.txt se ha creado en " + Carpeta.getAbsolutePath(), "Mensaje", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException Error){
                //Si el archivo no se puede crear o escribir se muestra un mensaje de error.
                JOptionPane.showMessageDialog(this, "No se pudo crear el archivo Nómina.txt", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    //Creamos un método para gestionar los eventos generados en la ventana.
    @Override
    public void actionPerformed(ActionEvent Evento){

        //Si se selecciona Agregar empleado se abre la ventana para agregar empleados.
        if (Evento.getSource() == ItemAgregar){
            VentanaAgregarEmpleado MiVentanaAgregar = new VentanaAgregarEmpleado(Empleados);
            MiVentanaAgregar.setVisible(true);
        }

        //Si se selecciona Calcular nómina se abre la ventana con la tabla de la nómina.
        if (Evento.getSource() == ItemCalcular){
            VentanaNomina MiVentanaNomina = new VentanaNomina(Empleados);
            MiVentanaNomina.setVisible(true);
        }

        //Si se selecciona Guardar archivo se guarda la nómina en un archivo de texto.
        if (Evento.getSource() == ItemGuardar){
            GuardarArchivo();
        }
    }
}
