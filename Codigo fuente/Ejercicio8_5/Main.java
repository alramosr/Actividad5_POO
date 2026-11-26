package Ejercicio8_5;

//Creación clase Main.
public class Main {
    public static void main(String[] args){

        //Creación del hotel con sus diez habitaciones.
        Hotel MiHotel = new Hotel();

        //Creación de la ventana principal.
        VentanaPrincipal MiVentanaPrincipal = new VentanaPrincipal(MiHotel);

        //Hacemos visible la ventana principal.
        MiVentanaPrincipal.setVisible(true);

    }
}
