package Ejercicio8_4;

//Creación de la clase Empleado (empleado de una empresa).
public class Empleado {

    //Sección para declaración de atributos.
    String Nombre;
    String Apellidos;
    TipoCargo Cargo;
    TipoGenero Genero;
    double SalarioDia;
    int DiasTrabajados; //De 1 a 31 días al mes.
    double OtrosIngresos;
    double PagosSalud;
    double AportePensiones;

    //Creamos el constructor que inicializa los atributos del empleado.
    public Empleado(String Nombre, String Apellidos, TipoCargo Cargo, TipoGenero Genero, double SalarioDia, int DiasTrabajados, double OtrosIngresos, double PagosSalud, double AportePensiones){

        //Asignamos los valores recibidos a los atributos.
        this.Nombre = Nombre;
        this.Apellidos = Apellidos;
        this.Cargo = Cargo;
        this.Genero = Genero;
        this.SalarioDia = SalarioDia;
        this.DiasTrabajados = DiasTrabajados;
        this.OtrosIngresos = OtrosIngresos;
        this.PagosSalud = PagosSalud;
        this.AportePensiones = AportePensiones;
    }

    //Creamos un método get para el nombre.
    public String GetNombre(){

        //Retornamos el nombre.
        return Nombre;
    }

    //Creamos un método get para los apellidos.
    public String GetApellidos(){

        //Retornamos los apellidos.
        return Apellidos;
    }

    //Creamos un método get para el cargo.
    public TipoCargo GetCargo(){

        //Retornamos el cargo.
        return Cargo;
    }

    //Creamos un método get para el género.
    public TipoGenero GetGenero(){

        //Retornamos el género.
        return Genero;
    }

    //Creamos un método get para el salario por día.
    public double GetSalarioDia(){

        //Retornamos el salario por día.
        return SalarioDia;
    }

    //Creamos un método get para los días trabajados.
    public int GetDiasTrabajados(){

        //Retornamos los días trabajados.
        return DiasTrabajados;
    }

    //Creamos un método get para los otros ingresos.
    public double GetOtrosIngresos(){

        //Retornamos los otros ingresos.
        return OtrosIngresos;
    }

    //Creamos un método get para los pagos por salud.
    public double GetPagosSalud(){

        //Retornamos los pagos por salud.
        return PagosSalud;
    }

    //Creamos un método get para el aporte a pensiones.
    public double GetAportePensiones(){

        //Retornamos el aporte a pensiones.
        return AportePensiones;
    }

    //Creamos un método set para el nombre.
    public void SetNombre(String Nombre){

        //Asignamos el nuevo valor.
        this.Nombre = Nombre;
    }

    //Creamos un método set para los apellidos.
    public void SetApellidos(String Apellidos){

        //Asignamos el nuevo valor.
        this.Apellidos = Apellidos;
    }

    //Creamos un método set para el cargo.
    public void SetCargo(TipoCargo Cargo){

        //Asignamos el nuevo valor.
        this.Cargo = Cargo;
    }

    //Creamos un método set para el género.
    public void SetGenero(TipoGenero Genero){

        //Asignamos el nuevo valor.
        this.Genero = Genero;
    }

    //Creamos un método set para el salario por día.
    public void SetSalarioDia(double SalarioDia){

        //Asignamos el nuevo valor.
        this.SalarioDia = SalarioDia;
    }

    //Creamos un método set para los días trabajados.
    public void SetDiasTrabajados(int DiasTrabajados){

        //Asignamos el nuevo valor.
        this.DiasTrabajados = DiasTrabajados;
    }

    //Creamos un método set para los otros ingresos.
    public void SetOtrosIngresos(double OtrosIngresos){

        //Asignamos el nuevo valor.
        this.OtrosIngresos = OtrosIngresos;
    }

    //Creamos un método set para los pagos por salud.
    public void SetPagosSalud(double PagosSalud){

        //Asignamos el nuevo valor.
        this.PagosSalud = PagosSalud;
    }

    //Creamos un método set para el aporte a pensiones.
    public void SetAportePensiones(double AportePensiones){

        //Asignamos el nuevo valor.
        this.AportePensiones = AportePensiones;
    }
    //Creamos un método para calcular el salario mensual del empleado.
    public double CalcularNomina(){

        //Inicializamos una variable con el cálculo ((días trabajados * salario por día) + otros ingresos - pagos por salud - aporte pensiones).
        double SalarioMensual = (DiasTrabajados * SalarioDia) + OtrosIngresos - PagosSalud - AportePensiones;

        //Retornamos la variable.
        return SalarioMensual;
    }
}
