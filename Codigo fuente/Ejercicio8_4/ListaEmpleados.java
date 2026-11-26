package Ejercicio8_4;

//Importamos la clase Vector para guardar los empleados.
import java.util.Vector;

//Creación de la clase ListaEmpleados (lista con los empleados de la empresa).
public class ListaEmpleados {

    //Sección para declaración de atributos.
    Vector<Empleado> Lista; //Vector con los empleados de la empresa.

    //Creamos el constructor que crea el vector de empleados vacío.
    public ListaEmpleados(){

        //Creamos el vector de empleados.
        Lista = new Vector<Empleado>();
    }

    //Creamos un método get para la lista de empleados.
    public Vector<Empleado> GetLista(){

        //Retornamos la lista de empleados.
        return Lista;
    }

    //Creamos un método set para la lista de empleados.
    public void SetLista(Vector<Empleado> Lista){

        //Asignamos el nuevo valor.
        this.Lista = Lista;
    }
    //Creamos un método para agregar un empleado a la lista.
    public void AgregarEmpleado(Empleado MiEmpleado){

        //Agregamos el empleado al vector.
        Lista.add(MiEmpleado);
    }

    //Creamos un método para calcular el total de la nómina mensual de la empresa.
    public double CalcularTotalNomina(){

        //Inicializamos en cero la variable del total (en el libro el total se acumulaba en un atributo y crecía cada vez que se calculaba).
        double TotalNomina = 0;

        //Recorremos el vector sumando el salario mensual de cada empleado.
        for (int i = 0; i < Lista.size(); i++){
            TotalNomina = TotalNomina + Lista.elementAt(i).CalcularNomina();
        }

        //Retornamos la variable.
        return TotalNomina;
    }

    //Creamos un método que convierte la lista de empleados en una matriz para la tabla (nombre, apellidos y sueldo).
    public String[][] ObtenerMatriz(){

        //Creamos la matriz con una fila por empleado y tres columnas.
        String[][] Datos = new String[Lista.size()][3];

        //Recorremos el vector llenando cada fila de la matriz.
        for (int i = 0; i < Lista.size(); i++){
            Empleado MiEmpleado = Lista.elementAt(i);
            Datos[i][0] = MiEmpleado.GetNombre();
            Datos[i][1] = MiEmpleado.GetApellidos();
            Datos[i][2] = String.format("%.2f", MiEmpleado.CalcularNomina());
        }

        //Retornamos la matriz.
        return Datos;
    }

    //Creamos un método que convierte los datos de los empleados y el total de la nómina a texto.
    public String ConvertirTexto(){

        //Inicializamos una variable para guardar el texto.
        String Texto = "";

        //Recorremos el vector concatenando los datos de cada empleado y su sueldo mensual.
        for (int i = 0; i < Lista.size(); i++){
            Empleado MiEmpleado = Lista.elementAt(i);
            Texto = Texto + "Nombre = " + MiEmpleado.GetNombre() + "\n"
                    + "Apellidos = " + MiEmpleado.GetApellidos() + "\n"
                    + "Cargo = " + MiEmpleado.GetCargo() + "\n"
                    + "Género = " + MiEmpleado.GetGenero() + "\n"
                    + "Salario por día = $" + MiEmpleado.GetSalarioDia() + "\n"
                    + "Días trabajados = " + MiEmpleado.GetDiasTrabajados() + "\n"
                    + "Otros ingresos = $" + MiEmpleado.GetOtrosIngresos() + "\n"
                    + "Pagos por salud = $" + MiEmpleado.GetPagosSalud() + "\n"
                    + "Aporte pensiones = $" + MiEmpleado.GetAportePensiones() + "\n"
                    + "Sueldo mensual = $" + String.format("%.2f", MiEmpleado.CalcularNomina()) + "\n"
                    + "---------\n";
        }

        //Agregamos al final el total de la nómina.
        Texto = Texto + "Total nómina = $" + String.format("%.2f", CalcularTotalNomina());

        //Retornamos el texto.
        return Texto;
    }
}
