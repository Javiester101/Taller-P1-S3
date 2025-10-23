import java.util.Scanner;
/**3.12 (La clase Factura) Cree una clase llamada Factura que una ferretería podría utilizar para representar
 * una factura para un artículo vendido en la tienda. Una Factura debe incluir cuatro piezas de información
 * como variables de instancia: un número de pieza (tipo String), la descripción de la pieza (tipo String),
 * la cantidad de artículos de ese tipo que se van a comprar (tipo int) y el precio por artículo (double).
 * Su clase debe tener un constructor que inicialice las cuatro variables de instancia. Proporcione un
 * método establecer y un método obtener para cada variable de instancia. Además, proporcione un método
 * llamado obtenerMontoFactura, que calcule el monto de la factura (es decir, que multiplique la cantidad
 * de artículos por el precio de cada uno) y después devuelva ese monto como un valor double.
 * Si la cantidad no es positiva, debe establecerse en 0. Si el precio por artículo no es positivo,
 * debe establecerse en 0.0. Escriba una aplicación de prueba llamada PruebaFactura, que demuestre las
 * capacidades de la clase Factura.*/
public class Factura {
    private String numeroPieza;
    private String descripcion;
    private int cantidad;
    private double precio;
    /**Constructores Y Destructores*/
    public Factura(String numeroPieza, String descripcion, int cantidad, double precio) {
        this.numeroPieza = numeroPieza;
        this.descripcion = descripcion;
        setCantidad(cantidad);
        setPrecio(precio);
    }
    /**Getters and Setters*/
    public String getNumeroPieza() {
        return numeroPieza;
    }
    public void setNumeroPieza(String numeroPieza) {
        this.numeroPieza = numeroPieza;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public int getCantidad() {
        return cantidad;
    }
    public void setCantidad(int cantidad) {
        if (cantidad > 0) {
            this.cantidad = cantidad;
        } else {
            this.cantidad = 0;
        }
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        if (precio > 0.0) {
            this.precio = precio;
        } else {
            this.precio = 0.0;
        }

    }
    public double montofactura(){
        return this.cantidad * this.precio;
    }

    public String facturaCompleta(){
        StringBuilder sc = new StringBuilder();
        sc.append("Numero de pieza: " + this.numeroPieza + "\n");
        sc.append("Descripcion: " + this.descripcion + "\n");
        sc.append("Cantidad: " + this.cantidad + "\n");
        sc.append("Precio: " + this.precio + "\n");
        sc.append("Monto de la factura: " + this.montofactura());
        return sc.toString();
    }
    public void ObtenerdatosFerreteria(Scanner sc, Factura f1){
        System.out.println("Ingrese el numero de pieza: ");
        f1.setNumeroPieza(sc.nextLine());
        System.out.println("Ingrese la descripcion de la pieza: ");
        f1.setDescripcion(sc.nextLine());
        do {
            System.out.println("Ingrese la cantidad de pieza: ");
            if (sc.hasNextInt()) {
                int cantidad = sc.nextInt();
                f1.setCantidad(cantidad);
                sc.nextLine();
            } else {
                System.out.println("Entrada inválida. Ingrese un número entero para la cantidad.");
                sc.nextLine();
                f1.setCantidad(0);
            }
            if (f1.getCantidad() < 0) {
                System.out.println("No ingrese números negativos para la cantidad");
            }
            System.out.println("Ingrese el precio de la pieza: ");
            if (sc.hasNextDouble()) {
                double precio = sc.nextDouble();
                f1.setPrecio(precio);
                sc.nextLine();
            } else {
                System.out.println("Entrada inválida. Ingrese un número para el precio.");
                sc.nextLine();
                f1.setPrecio(0.0);
            }
            if (f1.getPrecio() < 0){
                System.out.println("No ingrese números negativos para el precio");
            }
        } while (f1.getCantidad() < 0 || f1.getPrecio() < 0);
    }
}
