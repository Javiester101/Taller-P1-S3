/**3.16 (Calculadora de la frecuencia cardiaca esperada) Mientras se ejercita, puede usar un monitor de frecuencia cardiaca
 para ver que su corazón permanezca dentro de un rango seguro sugerido por sus entrenadores y doctores.
 Cree una clase llamada FrecuenciasCardiacas.
 Los atributos de la clase deben incluir el primer nombre de la persona, su apellido y fecha de nacimiento
 (la cual debe consistir de atributos independientes para el mes, día y año de nacimiento).
 Su clase debe tener un constructor que reciba estos datos como parámetros. Para cada atributo debe proveer métodos establecer y obtener.
 La clase también debe incluir un método que calcule y devuelva la edad de la persona (en años),
 un método que calcule y devuelva la frecuencia cardiaca máxima de esa persona, y otro método que calcule y devuelva la
 frecuencia cardiaca esperada de la persona. Escriba una aplicación de Java que pida la información de la persona,
 cree una instancia de un objeto de la clase FrecuenciasCardiacas e imprima la información a partir de ese objeto
 (incluyendo el primer nombre de la persona, su apellido y fecha de nacimiento), y que después calcule e imprima
 la edad de la persona en (años), frecuencia cardiaca máxima y rango de frecuencia cardiaca esperada. */
import java.time.LocalDate;
import java.time.Period;
/**De acuerdo con la Asociación Estadounidense del Corazón (AHA) (www.americanheart.org/presenter. jhtml?identifier=4736),
 la fórmula para calcular su frecuencia cardiaca máxima en pulsos por minuto es 220 menos su edad en años.
 Su frecuencia cardiaca esperada tiene un rango que está entre el 50 y el 85% de su frecuencia cardiaca máxima.
 [Nota: estas fórmulas son estimaciones proporcionadas por la AHA. Las frecuencias cardiacas máxima y esperada pueden
 variar con base en la salud, condición física y sexo del individuo. Siempre debe consultar un médico o a un profesional
 de la salud antes de empezar o modificar un programa de ejercicios].*/
public class FrecuenciaCardiaca {
    private String nombre;
    private String apellido;
    private int dia;
    private int mes;
    private int anio;

    public FrecuenciaCardiaca(String nombre, String apellido, int dia, int mes, int anio) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getApellido() {
        return apellido;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public int getDia() {
        return dia;
    }
    public void setDia(int dia) {
        this.dia = dia;
    }
    public int getMes() {
        return mes;
    }
    public void setMes(int mes) {
        this.mes = mes;
    }
    public int getAnio() {
        return anio;
    }
    public void setAnio(int anio) {
        this.anio = anio;
    }
    public String detallePaciente(){
        StringBuilder str = new StringBuilder();
        str.append("Nombre del paciente: " + this.nombre);
        str.append("Apellido del paciente: " + this.apellido);
        str.append("Fecha de nacimiento del paciente: " + this.dia + "/" + this.mes + "/" + this.anio);
        return str.toString();
    }
    public void calcularFrecuenciaCardiacaMaxima(int dia,int mes,int anio){
        LocalDate today = LocalDate.now();
        LocalDate birthDate = LocalDate.of(anio, mes, dia);
        Period period = Period.between(birthDate, today);
        int Edad = period.getYears();
        System.out.println("La edad es: " + Edad);

        int pmm = (220 - period.getYears());
        System.out.println("La frecuencia cardiaca máxima en pmm es de: " + pmm);

        double min = pmm * 0.50;
        double max = pmm * 0.85;
        System.out.println("El rango de la frecuencia cardiaca esperada es de: " + min + " a " + max);
    }
}