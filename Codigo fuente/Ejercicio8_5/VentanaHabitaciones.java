package Ejercicio8_5;

//Importamos las clases necesarias para la interfaz gráfica, los layouts y los eventos.
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;

//Creación de la clase VentanaHabitaciones (ventana con las diez habitaciones del hotel y su disponibilidad).
public class VentanaHabitaciones extends JFrame implements ActionListener {

    //Sección para declaración de atributos.
    Container Contenedor; //Contenedor de los elementos gráficos.
    JPanel PanelHabitaciones, PanelReserva; //Paneles de las habitaciones y de la reserva.
    JLabel[] Habitaciones; //Etiquetas con el número de cada habitación.
    JLabel[] Disponibilidades; //Etiquetas con la disponibilidad de cada habitación.
    JLabel HabitacionSeleccionada; //Etiqueta de la habitación a reservar.
    JSpinner CampoHabitacionSeleccionada; //Selector numérico de la habitación a reservar.
    SpinnerNumberModel ModeloSpinner; //Modelo numérico del selector (de 1 a 10).
    JButton Aceptar; //Botón para reservar la habitación seleccionada.
    Hotel MiHotel; //Hotel con sus habitaciones.

    //Creamos el constructor de la ventana.
    public VentanaHabitaciones(Hotel MiHotel){

        //Guardamos el hotel y creamos los componentes gráficos de la ventana.
        this.MiHotel = MiHotel;
        Inicio();

        //Establecemos el título, el tamaño y la posición de la ventana.
        setTitle("Habitaciones");
        setSize(760, 260);
        setLocationRelativeTo(null);

        //Establecemos que el tamaño de la ventana no se puede cambiar.
        setResizable(false);
    }

    //Creamos un método para crear la ventana con sus componentes gráficos.
    private void Inicio(){

        //Obtenemos el panel de contenidos de la ventana y le asignamos un BorderLayout.
        Contenedor = getContentPane();
        Contenedor.setLayout(new BorderLayout());

        //Creamos el panel de las habitaciones con un GridLayout de 2 filas y 5 columnas (una celda por habitación).
        PanelHabitaciones = new JPanel(new GridLayout(2, 5, 10, 10));
        PanelHabitaciones.setBorder(BorderFactory.createEmptyBorder(15, 20, 10, 20));
        Habitaciones = new JLabel[10];
        Disponibilidades = new JLabel[10];

        //Recorremos las habitaciones creando sus etiquetas de número y disponibilidad.
        for (int i = 0; i < 10; i++){
            Habitacion MiHabitacion = MiHotel.GetListaHabitaciones().elementAt(i);
            Habitaciones[i] = new JLabel("Habitación " + MiHabitacion.GetNumeroHabitacion());

            //Si la habitación no está disponible se muestra "No disponible" en rojo.
            if (MiHabitacion.GetDisponible()){
                Disponibilidades[i] = new JLabel("Disponible");
                Disponibilidades[i].setForeground(new Color(0, 128, 0));
            } else {
                Disponibilidades[i] = new JLabel("No disponible");
                Disponibilidades[i].setForeground(Color.RED);
            }

            //Cada celda es un panel con el número arriba y la disponibilidad abajo.
            JPanel Celda = new JPanel(new GridLayout(2, 1));
            Celda.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
            Habitaciones[i].setHorizontalAlignment(SwingConstants.CENTER);
            Disponibilidades[i].setHorizontalAlignment(SwingConstants.CENTER);
            Celda.add(Habitaciones[i]);
            Celda.add(Disponibilidades[i]);
            PanelHabitaciones.add(Celda);
        }

        //Creamos el panel de la reserva con un FlowLayout (los componentes quedan uno al lado del otro).
        PanelReserva = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        HabitacionSeleccionada = new JLabel("Habitación a reservar:");
        ModeloSpinner = new SpinnerNumberModel();
        ModeloSpinner.setMinimum(1);
        ModeloSpinner.setMaximum(10);
        ModeloSpinner.setValue(1);
        CampoHabitacionSeleccionada = new JSpinner();
        CampoHabitacionSeleccionada.setModel(ModeloSpinner);
        Aceptar = new JButton("Aceptar");
        Aceptar.addActionListener(this);
        PanelReserva.add(HabitacionSeleccionada);
        PanelReserva.add(CampoHabitacionSeleccionada);
        PanelReserva.add(Aceptar);

        //Ubicamos los paneles en el centro y en el sur de la ventana.
        Contenedor.add(PanelHabitaciones, BorderLayout.CENTER);
        Contenedor.add(PanelReserva, BorderLayout.SOUTH);
    }

    //Creamos un método para gestionar los eventos generados en la ventana.
    @Override
    public void actionPerformed(ActionEvent Evento){

        //Si se pulsa Aceptar se revisa que la habitación esté disponible y se abre la ventana de ingreso.
        if (Evento.getSource() == Aceptar){
            int Numero = (int) CampoHabitacionSeleccionada.getValue();
            if (!MiHotel.BuscarHabitacionOcupada(Numero)){
                VentanaIngreso MiVentanaIngreso = new VentanaIngreso(MiHotel, Numero);
                setVisible(false);
                MiVentanaIngreso.setVisible(true);
            } else {
                //Si la habitación está ocupada se muestra un mensaje de error.
                JOptionPane.showMessageDialog(this, "La habitación está ocupada", "Mensaje", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
