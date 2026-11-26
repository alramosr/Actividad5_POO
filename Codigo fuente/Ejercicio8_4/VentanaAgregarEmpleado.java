package Ejercicio8_4;

//Importamos las clases necesarias para la interfaz gráfica y los eventos.
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

//Creación de la clase VentanaAgregarEmpleado (ventana para ingresar los datos de un empleado).
public class VentanaAgregarEmpleado extends JFrame implements ActionListener {

    //Sección para declaración de atributos.
    Container Contenedor; //Contenedor de los elementos gráficos.
    ListaEmpleados Lista; //Lista de empleados a la que se agregan los empleados.
    JLabel Nombre, Apellidos, Cargo, Genero, SalarioDia, NumeroDias, OtrosIngresos, PagosSalud, Pensiones; //Etiquetas de los datos.
    JTextField CampoNombre, CampoApellidos, CampoSalarioDia, CampoOtrosIngresos, CampoPagosSalud, CampoPensiones; //Campos de texto.
    JComboBox<String> CampoCargo; //Lista desplegable con los cargos.
    ButtonGroup GrupoGenero; //Grupo de los botones de radio del género.
    JRadioButton Masculino, Femenino; //Botones de radio del género.
    JSpinner CampoNumeroDias; //Selector numérico de los días trabajados.
    SpinnerNumberModel ModeloSpinner; //Modelo numérico del selector (de 1 a 31).
    JButton Agregar, Limpiar; //Botones para agregar el empleado y para borrar los campos.

    //Creamos el constructor de la ventana.
    public VentanaAgregarEmpleado(ListaEmpleados Lista){

        //Guardamos la lista de empleados y creamos los componentes gráficos de la ventana.
        this.Lista = Lista;
        Inicio();

        //Establecemos el título, el tamaño y la posición de la ventana.
        setTitle("Agregar Empleado");
        setSize(300, 400);
        setLocationRelativeTo(null);

        //Establecemos que el tamaño de la ventana no se puede cambiar.
        setResizable(false);
    }

    //Creamos un método para crear la ventana con sus componentes gráficos.
    private void Inicio(){

        //Obtenemos el panel de contenidos de la ventana y le quitamos el layout.
        Contenedor = getContentPane();
        Contenedor.setLayout(null);

        //Establecemos la etiqueta y el campo de texto del nombre.
        Nombre = new JLabel();
        Nombre.setText("Nombre:");
        Nombre.setBounds(20, 20, 135, 23);
        CampoNombre = new JTextField();
        CampoNombre.setBounds(160, 20, 110, 23);

        //Establecemos la etiqueta y el campo de texto de los apellidos.
        Apellidos = new JLabel();
        Apellidos.setText("Apellidos:");
        Apellidos.setBounds(20, 50, 135, 23);
        CampoApellidos = new JTextField();
        CampoApellidos.setBounds(160, 50, 110, 23);

        //Establecemos la etiqueta y la lista desplegable del cargo.
        Cargo = new JLabel();
        Cargo.setText("Cargo:");
        Cargo.setBounds(20, 80, 135, 23);
        CampoCargo = new JComboBox<String>();
        CampoCargo.addItem("Directivo");
        CampoCargo.addItem("Estratégico");
        CampoCargo.addItem("Operativo");
        CampoCargo.setBounds(160, 80, 110, 23);

        //Establecemos la etiqueta y los botones de radio del género (en un grupo, solo se puede elegir uno).
        Genero = new JLabel();
        Genero.setText("Género:");
        Genero.setBounds(20, 110, 100, 30);
        GrupoGenero = new ButtonGroup();
        Masculino = new JRadioButton("Masculino", true);
        Masculino.setBounds(160, 110, 110, 30);
        Femenino = new JRadioButton("Femenino");
        Femenino.setBounds(160, 140, 110, 30);
        GrupoGenero.add(Masculino);
        GrupoGenero.add(Femenino);

        //Establecemos la etiqueta y el campo de texto del salario por día.
        SalarioDia = new JLabel();
        SalarioDia.setText("Salario por día:");
        SalarioDia.setBounds(20, 170, 135, 23);
        CampoSalarioDia = new JTextField();
        CampoSalarioDia.setBounds(160, 170, 110, 23);

        //Establecemos la etiqueta y el selector numérico de los días trabajados (de 1 a 31, inicia en 30).
        NumeroDias = new JLabel();
        NumeroDias.setText("Días trabajados al mes:");
        NumeroDias.setBounds(20, 200, 140, 23);
        ModeloSpinner = new SpinnerNumberModel();
        ModeloSpinner.setMinimum(1);
        ModeloSpinner.setMaximum(31);
        ModeloSpinner.setValue(30);
        CampoNumeroDias = new JSpinner();
        CampoNumeroDias.setModel(ModeloSpinner);
        CampoNumeroDias.setBounds(160, 200, 50, 23);

        //Establecemos la etiqueta y el campo de texto de otros ingresos.
        OtrosIngresos = new JLabel();
        OtrosIngresos.setText("Otros ingresos:");
        OtrosIngresos.setBounds(20, 230, 135, 23);
        CampoOtrosIngresos = new JTextField();
        CampoOtrosIngresos.setBounds(160, 230, 110, 23);

        //Establecemos la etiqueta y el campo de texto de los pagos por salud.
        PagosSalud = new JLabel();
        PagosSalud.setText("Pagos por salud:");
        PagosSalud.setBounds(20, 260, 135, 23);
        CampoPagosSalud = new JTextField();
        CampoPagosSalud.setBounds(160, 260, 110, 23);

        //Establecemos la etiqueta y el campo de texto del aporte a pensiones.
        Pensiones = new JLabel();
        Pensiones.setText("Aportes pensiones:");
        Pensiones.setBounds(20, 290, 135, 23);
        CampoPensiones = new JTextField();
        CampoPensiones.setBounds(160, 290, 110, 23);

        //Establecemos los botones Agregar y Borrar y les agregamos el oyente de eventos.
        Agregar = new JButton();
        Agregar.setText("Agregar");
        Agregar.setBounds(20, 325, 110, 25);
        Agregar.addActionListener(this);
        Limpiar = new JButton();
        Limpiar.setText("Borrar");
        Limpiar.setBounds(160, 325, 110, 25);
        Limpiar.addActionListener(this);

        //Añadimos cada componente gráfico al contenedor de la ventana.
        Contenedor.add(Nombre);
        Contenedor.add(CampoNombre);
        Contenedor.add(Apellidos);
        Contenedor.add(CampoApellidos);
        Contenedor.add(Cargo);
        Contenedor.add(CampoCargo);
        Contenedor.add(Genero);
        Contenedor.add(Masculino);
        Contenedor.add(Femenino);
        Contenedor.add(SalarioDia);
        Contenedor.add(CampoSalarioDia);
        Contenedor.add(NumeroDias);
        Contenedor.add(CampoNumeroDias);
        Contenedor.add(OtrosIngresos);
        Contenedor.add(CampoOtrosIngresos);
        Contenedor.add(PagosSalud);
        Contenedor.add(CampoPagosSalud);
        Contenedor.add(Pensiones);
        Contenedor.add(CampoPensiones);
        Contenedor.add(Agregar);
        Contenedor.add(Limpiar);
    }

    //Creamos un método que borra los campos de la ventana.
    private void LimpiarCampos(){

        //Dejamos en blanco los campos de texto y el selector de días vuelve a 30 (en el libro se ponía en 0, que está por fuera del rango de 1 a 31).
        CampoNombre.setText("");
        CampoApellidos.setText("");
        CampoCargo.setSelectedIndex(0);
        Masculino.setSelected(true);
        CampoSalarioDia.setText("");
        CampoNumeroDias.setValue(30);
        CampoOtrosIngresos.setText("");
        CampoPagosSalud.setText("");
        CampoPensiones.setText("");
    }

    //Creamos un método que crea el empleado con los datos ingresados y lo agrega a la lista.
    private void AniadirEmpleado(){

        //Según el cargo seleccionado en la lista desplegable se asigna el valor del enumerado.
        TipoCargo TipoC;
        String ItemSeleccionado = (String) CampoCargo.getSelectedItem();
        if (ItemSeleccionado.equals("Directivo")){
            TipoC = TipoCargo.DIRECTIVO;
        } else if (ItemSeleccionado.equals("Estratégico")){
            TipoC = TipoCargo.ESTRATEGICO;
        } else {
            TipoC = TipoCargo.OPERATIVO;
        }

        //Según el botón de radio seleccionado se asigna el género.
        TipoGenero TipoG;
        if (Masculino.isSelected()){
            TipoG = TipoGenero.MASCULINO;
        } else {
            TipoG = TipoGenero.FEMENINO;
        }

        try {
            //Obtenemos el nombre y los apellidos; si alguno está vacío se lanza una excepción.
            String ValorNombre = CampoNombre.getText().trim();
            String ValorApellidos = CampoApellidos.getText().trim();
            if (ValorNombre.isEmpty() || ValorApellidos.isEmpty()){
                throw new Exception("Campo nulo");
            }

            //Obtenemos y convertimos los valores numéricos.
            double ValorSalarioDia = Double.parseDouble(CampoSalarioDia.getText().trim());
            int ValorDias = (int) CampoNumeroDias.getValue();
            double ValorOtrosIngresos = Double.parseDouble(CampoOtrosIngresos.getText().trim());
            double ValorPagosSalud = Double.parseDouble(CampoPagosSalud.getText().trim());
            double ValorPensiones = Double.parseDouble(CampoPensiones.getText().trim());

            //Creamos el empleado y lo agregamos a la lista.
            Empleado MiEmpleado = new Empleado(ValorNombre, ValorApellidos, TipoC, TipoG, ValorSalarioDia, ValorDias, ValorOtrosIngresos, ValorPagosSalud, ValorPensiones);
            Lista.AgregarEmpleado(MiEmpleado);

            //Mensaje de confirmación y se limpian los campos para el siguiente empleado.
            JOptionPane.showMessageDialog(this, "El empleado ha sido agregado", "Mensaje", JOptionPane.INFORMATION_MESSAGE);
            LimpiarCampos();
        } catch (Exception Error){
            //Si un campo está vacío o un valor no es numérico se muestra un mensaje de error.
            JOptionPane.showMessageDialog(this, "Campo nulo o error en formato de número", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    //Creamos un método para gestionar los eventos generados en la ventana.
    @Override
    public void actionPerformed(ActionEvent Evento){

        //Si se pulsa Agregar se agrega el empleado a la lista.
        if (Evento.getSource() == Agregar){
            AniadirEmpleado();
        }

        //Si se pulsa Borrar se limpian los campos.
        if (Evento.getSource() == Limpiar){
            LimpiarCampos();
        }
    }
}
