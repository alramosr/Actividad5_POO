package Ejercicio8_5;

//Importamos las clases necesarias para la interfaz gráfica y los eventos.
import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;

//Creación de la clase VentanaPrincipal (ventana con el menú para gestionar el ingreso y la salida de huéspedes).
public class VentanaPrincipal extends JFrame implements ActionListener {

    //Sección para declaración de atributos.
    Container Contenedor; //Contenedor de los elementos gráficos.
    JMenuBar BarraMenu; //Barra de menús de la ventana.
    JMenu MenuOpciones; //Menú de la barra de menús.
    JMenuItem ItemConsultar, ItemSalida; //Ítems del menú.
    JLabel Instruccion; //Etiqueta con la instrucción de uso.
    Hotel MiHotel; //Hotel con sus habitaciones.

    //Creamos el constructor de la ventana.
    public VentanaPrincipal(Hotel MiHotel){

        //Guardamos el hotel y creamos los componentes gráficos de la ventana.
        this.MiHotel = MiHotel;
        Inicio();

        //Establecemos el título, el tamaño y la posición de la ventana.
        setTitle("Hotel");
        setSize(280, 380);
        setLocationRelativeTo(null);

        //Establecemos que el botón de cerrar termina la aplicación y que el tamaño no se puede cambiar.
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    //Creamos un método para crear la ventana con sus componentes gráficos.
    private void Inicio(){

        //Obtenemos el panel de contenidos de la ventana y le asignamos un BorderLayout.
        Contenedor = getContentPane();
        Contenedor.setLayout(new BorderLayout());

        //Creamos la barra de menús, el menú y sus dos ítems.
        BarraMenu = new JMenuBar();
        MenuOpciones = new JMenu("Menú");
        ItemConsultar = new JMenuItem("Consultar habitaciones");
        ItemSalida = new JMenuItem("Salida de huéspedes");
        MenuOpciones.add(ItemConsultar);
        MenuOpciones.add(ItemSalida);
        BarraMenu.add(MenuOpciones);
        setJMenuBar(BarraMenu);

        //Agregamos a cada ítem el oyente de eventos.
        ItemConsultar.addActionListener(this);
        ItemSalida.addActionListener(this);

        //Establecemos la etiqueta con la instrucción de uso en el centro de la ventana.
        Instruccion = new JLabel("Seleccione una opción del menú.", SwingConstants.CENTER);
        Contenedor.add(Instruccion, BorderLayout.CENTER);
    }

    //Creamos un método que pide el número de la habitación a entregar y abre la ventana de salida.
    private void SalidaHuesped(){

        //Pedimos el número de la habitación con un cuadro de diálogo de entrada.
        String Texto = JOptionPane.showInputDialog(this, "Ingrese número de habitación", "Salida de huéspedes", JOptionPane.QUESTION_MESSAGE);

        //Si se pulsa Cancelar no se hace nada.
        if (Texto == null){
            return;
        }

        try {
            //Convertimos el texto ingresado a número entero.
            int Numero = Integer.parseInt(Texto.trim());

            //Validamos el número y que la habitación esté ocupada antes de abrir la ventana de salida.
            if (Numero < 1 || Numero > 10){
                JOptionPane.showMessageDialog(this, "El número de habitación debe estar entre 1 y 10", "Mensaje", JOptionPane.INFORMATION_MESSAGE);
            } else if (MiHotel.BuscarHabitacionOcupada(Numero)){
                VentanaSalida MiVentanaSalida = new VentanaSalida(MiHotel, Numero);
                MiVentanaSalida.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "La habitación ingresada no ha sido ocupada", "Mensaje", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException Error){
            //Si el dato ingresado no es un número se muestra un mensaje de error.
            JOptionPane.showMessageDialog(this, "Campo nulo o error en formato de número", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    //Creamos un método para gestionar los eventos generados en la ventana.
    @Override
    public void actionPerformed(ActionEvent Evento){

        //Si se selecciona Consultar habitaciones se abre la ventana con las habitaciones.
        if (Evento.getSource() == ItemConsultar){
            VentanaHabitaciones MiVentanaHabitaciones = new VentanaHabitaciones(MiHotel);
            MiVentanaHabitaciones.setVisible(true);
        }

        //Si se selecciona Salida de huéspedes se pide el número de la habitación.
        if (Evento.getSource() == ItemSalida){
            SalidaHuesped();
        }
    }
}
