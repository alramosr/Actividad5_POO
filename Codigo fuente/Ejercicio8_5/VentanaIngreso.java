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

//Creación de la clase VentanaIngreso (ventana para registrar el ingreso de un huésped a una habitación).
public class VentanaIngreso extends JFrame implements ActionListener {

    //Sección para declaración de atributos.
    Container Contenedor; //Contenedor de los elementos gráficos.
    JLabel Habitacion, FechaIngreso, Huesped, Nombre, Apellidos, DocumentoIdentidad; //Etiquetas de la ventana.
    JTextField CampoFechaIngreso, CampoNombre, CampoApellidos, CampoDocumentoIdentidad; //Campos de texto.
    JButton Aceptar, Cancelar; //Botones para registrar o cancelar el ingreso.
    int NumeroHabitacionReservada; //Número de la habitación seleccionada.
    Hotel MiHotel; //Hotel con sus habitaciones.

    //Creamos el constructor de la ventana.
    public VentanaIngreso(Hotel MiHotel, int NumeroHabitacionReservada){

        //Guardamos el hotel y la habitación, y creamos los componentes gráficos de la ventana.
        this.MiHotel = MiHotel;
        this.NumeroHabitacionReservada = NumeroHabitacionReservada;
        Inicio();

        //Establecemos el título, el tamaño y la posición de la ventana.
        setTitle("Ingreso");
        setSize(330, 270);
        setLocationRelativeTo(null);

        //Establecemos que el tamaño de la ventana no se puede cambiar.
        setResizable(false);
    }

    //Creamos un método que agrega un componente al contenedor en la celda (columna, fila) del GridBagLayout.
    private void Agregar(java.awt.Component Componente, GridBagConstraints Restricciones, int Columna, int Fila){

        //Ubicamos el componente en la celda indicada y lo agregamos al contenedor.
        Restricciones.gridx = Columna;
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

        //Establecemos la etiqueta con el número de la habitación (0,0).
        Habitacion = new JLabel("Habitación: " + NumeroHabitacionReservada);
        Agregar(Habitacion, C, 0, 0);

        //Establecemos la etiqueta (0,1) y el campo de texto (1,1) de la fecha de ingreso.
        FechaIngreso = new JLabel("Fecha (aaaa-mm-dd):");
        CampoFechaIngreso = new JTextField(10);
        Agregar(FechaIngreso, C, 0, 1);
        Agregar(CampoFechaIngreso, C, 1, 1);

        //Establecemos la etiqueta del huésped (0,2).
        Huesped = new JLabel("Huésped");
        Agregar(Huesped, C, 0, 2);

        //Establecemos la etiqueta (0,3) y el campo de texto (1,3) del nombre.
        Nombre = new JLabel("Nombre:");
        CampoNombre = new JTextField(10);
        Agregar(Nombre, C, 0, 3);
        Agregar(CampoNombre, C, 1, 3);

        //Establecemos la etiqueta (0,4) y el campo de texto (1,4) de los apellidos.
        Apellidos = new JLabel("Apellidos:");
        CampoApellidos = new JTextField(10);
        Agregar(Apellidos, C, 0, 4);
        Agregar(CampoApellidos, C, 1, 4);

        //Establecemos la etiqueta (0,5) y el campo de texto (1,5) del documento de identidad.
        DocumentoIdentidad = new JLabel("Doc. Identidad:");
        CampoDocumentoIdentidad = new JTextField(10);
        Agregar(DocumentoIdentidad, C, 0, 5);
        Agregar(CampoDocumentoIdentidad, C, 1, 5);

        //Establecemos los botones Aceptar (0,6) y Cancelar (1,6) y les agregamos el oyente de eventos.
        Aceptar = new JButton("Aceptar");
        Cancelar = new JButton("Cancelar");
        Aceptar.addActionListener(this);
        Cancelar.addActionListener(this);
        Agregar(Aceptar, C, 0, 6);
        Agregar(Cancelar, C, 1, 6);
    }

    //Creamos un método que valida los datos y registra el ingreso del huésped.
    private void RegistrarIngreso(){

        //Obtenemos los datos ingresados.
        String TextoFecha = CampoFechaIngreso.getText().trim();
        String ValorNombre = CampoNombre.getText().trim();
        String ValorApellidos = CampoApellidos.getText().trim();
        String ValorDocumento = CampoDocumentoIdentidad.getText().trim();

        //Los campos de entrada son obligatorios.
        if (TextoFecha.isEmpty() || ValorNombre.isEmpty() || ValorApellidos.isEmpty() || ValorDocumento.isEmpty()){
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            //Convertimos la fecha con el formato aaaa-mm-dd (no se aceptan fechas inexistentes como 2026-02-30).
            SimpleDateFormat FormatoFecha = new SimpleDateFormat("yyyy-MM-dd");
            FormatoFecha.setLenient(false);
            Date Fecha = FormatoFecha.parse(TextoFecha);

            //Convertimos el documento de identidad a número.
            long Documento = Long.parseLong(ValorDocumento);

            //Creamos el huésped con los datos de los campos de texto (en el libro se usaban por error las etiquetas).
            Huesped MiHuesped = new Huesped(ValorNombre, ValorApellidos, Documento);
            MiHuesped.SetFechaIngreso(Fecha);

            //Asignamos el huésped a la habitación y la marcamos como no disponible.
            Habitacion MiHabitacion = MiHotel.BuscarHabitacion(NumeroHabitacionReservada);
            MiHabitacion.SetMiHuesped(MiHuesped);
            MiHabitacion.SetDisponible(false);

            //Mensaje de confirmación y se cierra la ventana.
            JOptionPane.showMessageDialog(this, "El huésped ha sido registrado", "Mensaje", JOptionPane.INFORMATION_MESSAGE);
            setVisible(false);
        } catch (ParseException Error){
            //Si la fecha no tiene el formato aaaa-mm-dd se muestra un mensaje de error.
            JOptionPane.showMessageDialog(this, "La fecha no está en el formato solicitado", "Mensaje", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException Error){
            //Si el documento no es un número se muestra un mensaje de error.
            JOptionPane.showMessageDialog(this, "Campo nulo o error en formato de número", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    //Creamos un método para gestionar los eventos generados en la ventana.
    @Override
    public void actionPerformed(ActionEvent Evento){

        //Si se pulsa Aceptar se registra el ingreso del huésped.
        if (Evento.getSource() == Aceptar){
            RegistrarIngreso();
        }

        //Si se pulsa Cancelar se cierra la ventana.
        if (Evento.getSource() == Cancelar){
            setVisible(false);
        }
    }
}
