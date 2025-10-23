import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Factura f1 = new Factura("","",0,0.0);

        System.out.print("DATOS DE LA FACTURA" + "\n");
        f1.ObtenerdatosFerreteria(sc,f1);


        System.out.println("FACTURA COMPLETA" + "\n");
        System.out.println(f1.facturaCompleta());

        sc.close();
    }
}
