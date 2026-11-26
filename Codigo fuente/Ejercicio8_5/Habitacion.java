package Ejercicio8_5;

//Creación de la clase Habitacion (habitación del hotel que ocupa y desocupa un huésped).
public class Habitacion {

    //Sección para declaración de atributos.
    int NumeroHabitacion;
    boolean Disponible;
    double PrecioDia;
    Huesped MiHuesped; //Huésped que ocupa la habitación (null si está disponible).

    //Creamos el constructor que inicializa el número, la disponibilidad y el precio por día.
    public Habitacion(int NumeroHabitacion, boolean Disponible, double PrecioDia){

        //Asignamos los valores recibidos a los atributos.
        this.NumeroHabitacion = NumeroHabitacion;
        this.Disponible = Disponible;
        this.PrecioDia = PrecioDia;
    }

    //Creamos un método get para el número de la habitación.
    public int GetNumeroHabitacion(){

        //Retornamos el número de la habitación.
        return NumeroHabitacion;
    }

    //Creamos un método get para la disponibilidad.
    public boolean GetDisponible(){

        //Retornamos la disponibilidad.
        return Disponible;
    }

    //Creamos un método get para el precio por día.
    public double GetPrecioDia(){

        //Retornamos el precio por día.
        return PrecioDia;
    }

    //Creamos un método get para el huésped.
    public Huesped GetMiHuesped(){

        //Retornamos el huésped.
        return MiHuesped;
    }

    //Creamos un método set para el número de la habitación.
    public void SetNumeroHabitacion(int NumeroHabitacion){

        //Asignamos el nuevo valor.
        this.NumeroHabitacion = NumeroHabitacion;
    }

    //Creamos un método set para la disponibilidad.
    public void SetDisponible(boolean Disponible){

        //Asignamos el nuevo valor.
        this.Disponible = Disponible;
    }

    //Creamos un método set para el precio por día.
    public void SetPrecioDia(double PrecioDia){

        //Asignamos el nuevo valor.
        this.PrecioDia = PrecioDia;
    }

    //Creamos un método set para el huésped.
    public void SetMiHuesped(Huesped MiHuesped){

        //Asignamos el nuevo valor.
        this.MiHuesped = MiHuesped;
    }
}
