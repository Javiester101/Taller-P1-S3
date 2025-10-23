import java.util.Scanner;

/** (La clase Empleado) Cree una clase llamada Empleado, que incluya tres variables de instancia: un primer nombre (tipo String),
 un apellido paterno (tipo String) y un salario mensual (double). Su clase debe tener un constructor que
 inicialice las tres variables de instancia. Proporcione un método establecer y un método obtener para cada variable dei
 nstancia. Si el salario mensual no es positivo, no establezca su valor. Escriba una aplicación de prueba llamada
 PruebaEmpleado, que demuestre las capacidades de la clase Empleado. Cree dos objetos Empleado y muestre el salario
 anual de cada objeto. Después, proporcione a cada Empleado un aumento del 10% y muestre el salario anual de cada
 Empleado otra vez.*/

public class Empleador {
    private String nombre;
    private String apellido;
    private double salario;
    /**Getters and Setters*/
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
    public double getSalario() {
        return salario;
    }
    public void setSalario(double salario) {
        if (salario > 0) {
            this.salario = salario;
        }
    }

    public double  salarioAnual(){
        return this.salario * 12;
    }
    public void aumentodeSalario(double aumeto){
        this.salario = this.salario * (1 + aumeto /100);
    }
    /**Constructores y destrucores*/
    public Empleador(String nombre, String apellido, double salario) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.salario = salario;
    }

    public String detalle(){
        StringBuilder sc = new StringBuilder();
        sc.append("\nNombre: " + this.nombre);
        sc.append("\nApellido: " + this.apellido);
        sc.append("\nSalario: " + this.salario);
        return sc.toString();
    }

    public void solocitarDatosE2(Scanner sc, Empleador e2, int numero){

        System.out.println("-----------Datos del Empleado-------------" + numero);
        System.out.println("Ingrese el nombre del empleado: ");
        String nombre = sc.nextLine();
        e2.setNombre(nombre);
        System.out.println();
        System.out.println("Ingrese el apellido del empleado: ");
        String apellido = sc.nextLine();
        e2.setApellido(apellido);
        System.out.println();
        do {
            System.out.println("Ingrese el salario del empleado: ");
            if (sc.hasNextDouble()) {
                double salario = sc.nextDouble();
                e2.setSalario(salario);
                sc.nextLine();
                if (e2.getSalario()< 0){
                    System.out.println("No ingrese numeros negativos en para poner el sueldo");
                }
            } else  {
                System.out.println("Ingrese nuevamente el salario del empleado: ");
                sc.next();
                sc.nextLine();
            }
        } while (e2.getSalario() < 0);
    }
}