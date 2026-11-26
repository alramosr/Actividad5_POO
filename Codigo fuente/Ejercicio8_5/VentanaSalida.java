package Ejercicio8_5;

//Importamos las clases necesarias para la interfaz gráfica, el layout, los eventos y las fechas.
import java.awt.Container;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

//Creación de la clase VentanaSalida (ventana para registrar la salida de un huésped y calcular su pago).
public class VentanaSalida extends JFrame implements ActionListener {

    //Sección para declaración de atributos.
    Container Contenedor; //Contenedor de los elementos gráficos.
    JLabel Habitacion, FechaIngreso, FechaSalida, CantidadDias, TotalPago; //Etiquetas de la ventana.
    JTextField CampoFechaSalida; //Campo de texto de la fecha de salida.
    JButton Calcular, RegistrarSalida; //Botones para calcular el pago y registrar la salida.
    int NumeroHabitacion; //Número de la habitación ocupada.
    Habitacion HabitacionOcupada; //Habitación que se va a entregar.
    Hotel MiHotel; //Hotel con sus habitaciones.

    //Creamos el constructor de la ventana.
    public VentanaSalida(Hotel MiHotel, int NumeroHabitacion){

        //Guardamos el hotel y la habitación, y creamos los componentes gráficos de la ventana.
        this.MiHotel = MiHotel;
        this.NumeroHabitacion = NumeroHabitacion;
        HabitacionOcupada = MiHotel.BuscarHabitacion(NumeroHabitacion);
        Inicio();

        //Establecemos el título, el tamaño y la posición de la ventana.
        setTitle("Salida huéspedes");
        setSize(280, 300);
        setLocationRelativeTo(null);

        //Establecemos que el tamaño de la ventana no se puede cambiar.
        setResizable(false);
    }

    //Creamos un método que agrega un componente al contenedor en la fila indicada del GridBagLayout (columna 0).
    private void Agregar(java.awt.Component Componente, GridBagConstraints Restricciones, int Fila){

        //Ubicamos el componente en la fila indicada y lo agregamos al contenedor.
        Restricciones.gridx = 0;
        Restricciones.gridy = Fila;
        Contenedor.add(Componente, Restricciones);
    }

    //Creamos un método para crear la ventana con sus componentes gráficos.
    private void Inicio(){

        //Obtenemos el panel de contenidos de la ventana y le asignamos un GridBagLayout.
        Contenedor = getContentPane();
        Contenedor.setLayout(new GridBagLayout());

        //Definimos las restricciones del layout: los componentes se estiran a lo ancho y tienen 3 píxeles de margen.
        GridBagConstraints C = new GridBagConstraints();
        C.fill = GridBagConstraints.HORIZONTAL;
        C.insets = new Insets(3, 3, 3, 3);

        //Establecemos las etiquetas de la habitación (fila 0) y de la fecha de ingreso (fila 1).
        Habitacion = new JLabel("Habitación: " + NumeroHabitacion);
        FechaIngreso = new JLabel("Fecha de ingreso: " + MiHotel.BuscarFechaIngresoHabitacion(NumeroHabitacion));
        Agregar(Habitacion, C, 0);
        Agregar(FechaIngreso, C, 1);

        //Establecemos la etiqueta (fila 2) y el campo de texto (fila 3) de la fecha de salida.
        FechaSalida = new JLabel("Fecha de salida (aaaa-mm-dd):");
        CampoFechaSalida = new JTextField(10);
        Agregar(FechaSalida, C, 2);
        Agregar(CampoFechaSalida, C, 3);

        //Establecemos el botón Calcular (fila 4) y le agregamos el oyente de eventos.
        Calcular = new JButton("Calcular");
        Calcular.addActionListener(this);
        Agregar(Calcular, C, 4);

        //Establecemos las etiquetas de la cantidad de días (fila 5) y del total a pagar (fila 6).
        CantidadDias = new JLabel("Cantidad de días: ");
        TotalPago = new JLabel("Total: $");
        Agregar(CantidadDias, C, 5);
        Agregar(TotalPago, C, 6);

        //Establecemos el botón Registrar salida (fila 7), deshabilitado hasta que la fecha de salida sea correcta.
        RegistrarSalida = new JButton("Registrar salida");
        RegistrarSalida.setEnabled(false);
        RegistrarSalida.addActionListener(this);
        Agregar(RegistrarSalida, C, 7);
    }

    //Creamos un método que valida la fecha de salida y calcula los días de alojamiento y el total a pagar.
    private void CalcularPago(){

        try {
            //Convertimos la fecha de salida con el formato aaaa-mm-dd (no se aceptan fechas inexistentes).
            SimpleDateFormat FormatoFecha = new SimpleDateFormat("yyyy-MM-dd");
            FormatoFecha.setLenient(false);
            Date Fecha = FormatoFecha.parse(CampoFechaSalida.getText().trim());

            //La fecha de salida debe ser mayor que la fecha de ingreso.
            Huesped MiHuesped = HabitacionOcupada.GetMiHuesped();
            if (MiHuesped.GetFechaIngreso().compareTo(Fecha) < 0){

                //Calculamos los días de alojamiento y el total a pagar (días * precio por día).
                MiHuesped.SetFechaSalida(Fecha);
                int Dias = MiHuesped.ObtenerDiasAlojamiento();
                double Total = Dias * HabitacionOcupada.GetPrecioDia();

                //Mostramos los resultados y habilitamos el botón Registrar salida.
                CantidadDias.setText("Cantidad de días: " + Dias);
                TotalPago.setText("Total: $" + String.format("%,.0f", Total));
                RegistrarSalida.setEnabled(true);
            } else {
                //Si la fecha de salida no es mayor que la de ingreso se muestra un mensaje de error.
                RegistrarSalida.setEnabled(false);
                JOptionPane.showMessageDialog(this, "La fecha de salida debe ser mayor que la de ingreso", "Mensaje", JOptionPane.ERROR_MESSAGE);
            }
        } catch (ParseException Error){
            //Si la fecha no tiene el formato aaaa-mm-dd se muestra un mensaje de error.
            RegistrarSalida.setEnabled(false);
            JOptionPane.showMessageDialog(this, "La fecha no está en el formato solicitado", "Mensaje", JOptionPane.ERROR_MESSAGE);
        }
    }

    //Creamos un método para gestionar los eventos generados en la ventana.
    @Override
    public void actionPerformed(ActionEvent Evento){

        //Si se pulsa Calcular se calcula el pago del huésped.
        if (Evento.getSource() == Calcular){
            CalcularPago();
        }

        //Si se pulsa Registrar salida la habitación queda sin huésped y disponible.
        if (Evento.getSource() == RegistrarSalida){
            HabitacionOcupada.SetMiHuesped(null);
            HabitacionOcupada.SetDisponible(true);
            JOptionPane.showMessageDialog(this, "Se ha registrado la salida del huésped", "Mensaje", JOptionPane.INFORMATION_MESSAGE);
            setVisible(false);
        }
    }
}
