import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FrecuenciaCardiaca paciente1 = new FrecuenciaCardiaca("", "", 0, 0, 0);

        System.out.println("Paciente 1");
        System.out.printf("Ingrese nombre: ");
        paciente1.setNombre(sc.nextLine());
        System.out.printf("Ingrese apellido: ");
        paciente1.setApellido(sc.nextLine());
        System.out.print("Ingrese dia de nacimiento: ");
        paciente1.setDia(sc.nextInt());
        System.out.print("Ingrese mes de nacimiento: ");
        paciente1.setMes(sc.nextInt());
        System.out.print("Ingrese año de nacimiento: ");
        paciente1.setAnio(sc.nextInt());

        System.out.println(" Datos del Paciente ");
        paciente1.detallePaciente();
        System.out.println();
        paciente1.calcularFrecuenciaCardiacaMaxima(paciente1.getDia(), paciente1.getMes(), paciente1.getAnio());

        sc.close();
    }
}