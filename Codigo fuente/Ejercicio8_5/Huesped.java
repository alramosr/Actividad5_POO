package Ejercicio8_5;

//Importamos la clase Date para las fechas de ingreso y salida.
import java.util.Date;

//Creación de la clase Huesped (huésped que ocupa una habitación del hotel).
public class Huesped {

    //Sección para declaración de atributos.
    String Nombres;
    String Apellidos;
    long DocumentoIdentidad; //Es long porque una cédula de 10 dígitos puede no caber en un int.
    Date FechaIngreso;
    Date FechaSalida;

    //Creamos el constructor que inicializa los nombres, los apellidos y el documento del huésped.
    public Huesped(String Nombres, String Apellidos, long DocumentoIdentidad){

        //Asignamos los valores recibidos a los atributos.
        this.Nombres = Nombres;
        this.Apellidos = Apellidos;
        this.DocumentoIdentidad = DocumentoIdentidad;
    }

    //Creamos un método get para los nombres.
    public String GetNombres(){

        //Retornamos los nombres.
        return Nombres;
    }

    //Creamos un método get para los apellidos.
    public String GetApellidos(){

        //Retornamos los apellidos.
        return Apellidos;
    }

    //Creamos un método get para el documento de identidad.
    public long GetDocumentoIdentidad(){

        //Retornamos el documento de identidad.
        return DocumentoIdentidad;
    }

    //Creamos un método get para la fecha de ingreso.
    public Date GetFechaIngreso(){

        //Retornamos la fecha de ingreso.
        return FechaIngreso;
    }

    //Creamos un método get para la fecha de salida.
    public Date GetFechaSalida(){

        //Retornamos la fecha de salida.
        return FechaSalida;
    }

    //Creamos un método set para los nombres.
    public void SetNombres(String Nombres){

        //Asignamos el nuevo valor.
        this.Nombres = Nombres;
    }

    //Creamos un método set para los apellidos.
    public void SetApellidos(String Apellidos){

        //Asignamos el nuevo valor.
        this.Apellidos = Apellidos;
    }

    //Creamos un método set para el documento de identidad.
    public void SetDocumentoIdentidad(long DocumentoIdentidad){

        //Asignamos el nuevo valor.
        this.DocumentoIdentidad = DocumentoIdentidad;
    }

    //Creamos un método set para la fecha de ingreso.
    public void SetFechaIngreso(Date FechaIngreso){

        //Asignamos el nuevo valor.
        this.FechaIngreso = FechaIngreso;
    }

    //Creamos un método set para la fecha de salida.
    public void SetFechaSalida(Date FechaSalida){

        //Asignamos el nuevo valor.
        this.FechaSalida = FechaSalida;
    }
    //Creamos un método para calcular la cantidad de días de alojamiento del huésped.
    public int ObtenerDiasAlojamiento(){

        //Restamos la fecha de ingreso de la de salida (en milisegundos) y lo pasamos a días (86400000 milisegundos por día).
        int Dias = (int) Math.round((FechaSalida.getTime() - FechaIngreso.getTime()) / 86400000.0);

        //Retornamos la variable.
        return Dias;
    }
}
