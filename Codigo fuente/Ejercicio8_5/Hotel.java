package Ejercicio8_5;

//Importamos las clases necesarias para las fechas y el vector de habitaciones.
import java.text.SimpleDateFormat;
import java.util.Vector;

//Creación de la clase Hotel (hotel con diez habitaciones simples).
public class Hotel {

    //Sección para declaración de atributos.
    Vector<Habitacion> ListaHabitaciones; //Vector con las diez habitaciones del hotel.

    //Creamos el constructor que crea las diez habitaciones del hotel.
    public Hotel(){

        //Creamos el vector de habitaciones.
        ListaHabitaciones = new Vector<Habitacion>();

        //Las primeras cinco habitaciones cuestan $120 000 por día y las otras cinco $160 000; todas inician disponibles.
        for (int i = 1; i <= 10; i++){
            if (i <= 5){
                ListaHabitaciones.add(new Habitacion(i, true, 120000));
            } else {
                ListaHabitaciones.add(new Habitacion(i, true, 160000));
            }
        }
    }

    //Creamos un método get para la lista de habitaciones.
    public Vector<Habitacion> GetListaHabitaciones(){

        //Retornamos la lista de habitaciones.
        return ListaHabitaciones;
    }

    //Creamos un método set para la lista de habitaciones.
    public void SetListaHabitaciones(Vector<Habitacion> ListaHabitaciones){

        //Asignamos el nuevo valor.
        this.ListaHabitaciones = ListaHabitaciones;
    }
    //Creamos un método que retorna la habitación con el número dado (null si no existe).
    public Habitacion BuscarHabitacion(int Numero){

        //Recorremos el vector, si encontramos la habitación la retornamos.
        for (int i = 0; i < ListaHabitaciones.size(); i++){
            if (ListaHabitaciones.elementAt(i).GetNumeroHabitacion() == Numero){
                return ListaHabitaciones.elementAt(i);
            }
        }

        //Si no se encuentra se retorna null.
        return null;
    }

    //Creamos un método que retorna la fecha de ingreso del huésped de una habitación, con el formato aaaa-mm-dd.
    public String BuscarFechaIngresoHabitacion(int Numero){

        //Buscamos la habitación; si no existe o no tiene huésped se retorna un texto vacío.
        Habitacion MiHabitacion = BuscarHabitacion(Numero);
        if (MiHabitacion == null || MiHabitacion.GetMiHuesped() == null){
            return "";
        }

        //Retornamos la fecha de ingreso con formato.
        SimpleDateFormat FormatoFecha = new SimpleDateFormat("yyyy-MM-dd");
        return FormatoFecha.format(MiHabitacion.GetMiHuesped().GetFechaIngreso());
    }

    //Creamos un método que determina si una habitación está ocupada.
    public boolean BuscarHabitacionOcupada(int Numero){

        //Buscamos la habitación; está ocupada si existe y no está disponible.
        Habitacion MiHabitacion = BuscarHabitacion(Numero);
        return MiHabitacion != null && !MiHabitacion.GetDisponible();
    }
}
