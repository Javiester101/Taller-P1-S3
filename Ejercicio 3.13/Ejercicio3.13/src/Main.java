import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Empleador e1 = new Empleador("","",0.0);
        Empleador e2 = new Empleador("","",0.0);
        Scanner sc = new Scanner(System.in);
        e1.solocitarDatosE2(sc,e1,1);
        e2.solocitarDatosE2(sc,e2,2);
        System.out.println("-----Datos Empelado  1 Antes del Aumento ------");
        System.out.println(e1.detalle());
        System.out.printf("El salario anual es de: %.2f%n", e1.salarioAnual());
        System.out.printf("EL salario aumentado 10%% (mensual) es: %.2f%n", e1.getSalario());
        System.out.println("-----Datos Empelado  2 Antes del Aumento ------");
        System.out.println(e2.detalle());
        System.out.printf("El salario anual es de: %.2f%n", e2.salarioAnual());
        System.out.printf("EL salario aumentado 10%% (mensual) es: %.2f%n", e2.getSalario());
        e1.aumentodeSalario(10.0);
        e2.aumentodeSalario(10.0);
        System.out.println("----Datos Empelado  1 Actualizados----");
        System.out.println(e1.detalle());
        System.out.printf("El salario anual es de: %.2f%n", e1.salarioAnual());
        System.out.println("----Datos Empelado  2 Actualizados----");
        System.out.println(e2.detalle());
        System.out.printf("El salario anual es de: %.2f%n", e2.salarioAnual());

    }
}
