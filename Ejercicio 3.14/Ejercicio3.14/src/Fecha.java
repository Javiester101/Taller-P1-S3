/**Cree una clase llamada Fecha,que incluya tres variables de instancia:
 un mes (tipo int),
 un día (tipo int)
 y un año (tipo int).
 Su clase debe tener un constructor que inicialice las tres variables de instancia,
 y debe asumir que los valores que se proporcionan son correctos.
 Proporcione un método establecer y un método obtener para cada variable de instancia.
 Proporcione un método mostrarFecha, que muestre el mes, día y año, separados por barras diagonales (/).
 Escriba una aplicación de prueba llamada PruebaFecha, que demuestre las capacidades de la clase Fecha.   */
public class Fecha {
    private int mes;
    private  int dia;
    private  int año;
    /** Constructores y Getters and Setters*/
    public Fecha(int mes, int dia, int año) {
        this.mes = mes;
        this.dia = dia;
        this.año = año;
    }
    public int getMes() {
        return mes;
    }
    public void setMes(int mes) {
        this.mes = mes;
    }
    public int getDia() {
        return dia;
    }
    public void setDia(int dia) {
        this.dia = dia;
    }
    public int getAño() {
        return año;
    }
    public void setAño(int año) {
        this.año = año;
    }
    public String mostrarFecha(){
        StringBuilder sc = new StringBuilder();
        sc.append("La fecha es " + this.dia + "/" + this.mes + "/" + this.año);
        return sc.toString();
    }
}
