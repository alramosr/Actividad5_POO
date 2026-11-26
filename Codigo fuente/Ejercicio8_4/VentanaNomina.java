package Ejercicio8_4;

//Importamos las clases necesarias para la interfaz gráfica.
import java.awt.Container;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

//Creación de la clase VentanaNomina (ventana con la tabla de empleados y el total de la nómina).
public class VentanaNomina extends JFrame {

    //Sección para declaración de atributos.
    Container Contenedor; //Contenedor de los elementos gráficos.
    ListaEmpleados Lista; //Lista de empleados de la empresa.
    JLabel Empleados, Nomina; //Etiquetas de la lista de empleados y del total de la nómina.
    JTable Tabla; //Tabla con los datos de los empleados.
    JScrollPane Desplazamiento; //Barras de desplazamiento de la tabla (muestran también los títulos de las columnas).

    //Creamos el constructor de la ventana.
    public VentanaNomina(ListaEmpleados Lista){

        //Guardamos la lista de empleados y creamos los componentes gráficos de la ventana.
        this.Lista = Lista;
        Inicio();

        //Establecemos el título, el tamaño y la posición de la ventana.
        setTitle("Nómina de Empleados");
        setSize(400, 260);
        setLocationRelativeTo(null);

        //Establecemos que el tamaño de la ventana no se puede cambiar.
        setResizable(false);
    }

    //Creamos un método para crear la ventana con sus componentes gráficos.
    private void Inicio(){

        //Obtenemos el panel de contenidos de la ventana y le quitamos el layout.
        Contenedor = getContentPane();
        Contenedor.setLayout(null);

        //Establecemos la etiqueta de la lista de empleados.
        Empleados = new JLabel();
        Empleados.setText("Lista de empleados:");
        Empleados.setBounds(20, 10, 200, 23);

        //Creamos el modelo de la tabla con los títulos de las columnas y la matriz de empleados.
        String[] Titulos = {"NOMBRE", "APELLIDOS", "SUELDO"};
        DefaultTableModel Modelo = new DefaultTableModel(Lista.ObtenerMatriz(), Titulos);
        Tabla = new JTable(Modelo);
        Desplazamiento = new JScrollPane(Tabla);
        Desplazamiento.setBounds(20, 40, 345, 120);

        //Establecemos la etiqueta con el total de la nómina mensual.
        Nomina = new JLabel();
        Nomina.setText("Total nómina mensual = $ " + String.format("%.2f", Lista.CalcularTotalNomina()));
        Nomina.setBounds(20, 175, 345, 23);

        //Añadimos cada componente gráfico al contenedor de la ventana.
        Contenedor.add(Empleados);
        Contenedor.add(Desplazamiento);
        Contenedor.add(Nomina);
    }
}
