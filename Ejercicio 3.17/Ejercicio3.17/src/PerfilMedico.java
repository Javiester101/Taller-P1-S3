import java.time.LocalDate;
import java.time.Period;
import javax.swing.JOptionPane;
/**
 3.17 (Computarización de los registros médicos) Un tema relacionado con la salud que ha estado últimamente
 en las noticias es la computarización de los registros médicos. Esta posibilidad se está tratando con mucho
 cuidado, debido a las delicadas cuestiones de privacidad y seguridad, entre otras cosas.
 [Trataremos esas cuestiones en ejercicios posteriores]. La computarización de los registros médicos
 puede facilitar a los pacientes el proceso de compartir sus perfiles e historiales médicos con los diversos
 profesionales de la salud que consulten. Esto podría mejorar la calidad del servicio médico, ayudar a evitar
 conflictos de fármacos y prescripciones erróneas, reducir los costos y, en emergencias, podría ayudar a salvar vidas.
 En este ejercicio usted diseñará una clase “inicial” llamada PerfilMedico para una 100 Capítulo 3 Introducción a las clases,
 los objetos, los métodos y las cadenas persona. Los atributos de la clase deben incluir el primer nombre de la persona,
 su apellido, sexo, fecha de nacimiento (que debe consistir de atributos separados para el día, mes y año de nacimiento),
 altura (en centímetros) y peso (en kilogramos). Su clase debe tener un constructor que reciba estos datos. Para cada atributo,
 debe proveer los métodos establecer y obtener. La clase también debe incluir métodos que calculen y devuelvan la edad del usuario en años,
 la frecuencia cardiaca máxima y el rango de frecuencia cardiaca esperada (vea el ejercicio 3.16), además del índice de masa corporal (BM).
 Escriba una aplicación de Java que pida la información de la persona, cree una instancia de un objeto de la clase PerfilMedico
 para esa persona e imprima la información de ese objeto (incluyendo el primer nombre de la persona, apellido, sexo, fecha de nacimiento,
 altura y peso), y que después calcule e imprima la edad de esa persona en años, junto con el BMI, la frecuencia cardiaca máxima y
 el rango de frecuencia cardiaca esperada.
 También debe mostrar la tabla de valores del BMI VALORES DE BMI Bajo peso: menos de 18.5 Normal:entre 18.5 y 24.9
 Sobrepeso: entre 25 y 29.9 Obeso: 30 o más
 */
public class PerfilMedico {
    private String nombre;
    private String apellido;
    private String sexo;
    private int dia;
    private int mes;
    private int anio;
    private double altura; // en cm
    private double peso;   // en kg

    public PerfilMedico(String nombre, String apellido, String sexo,
                        int dia, int mes, int anio, double altura, double peso) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.sexo = sexo;
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
        this.altura = altura;
        this.peso = peso;
    }

    // Getters y setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }
    public int getDia() { return dia; }
    public void setDia(int dia) { this.dia = dia; }
    public int getMes() { return mes; }
    public void setMes(int mes) { this.mes = mes; }
    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }
    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }
    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    public double calcularMasaCorporal() {
        double alturaMetros = altura / 100.0;
        return peso / (alturaMetros * alturaMetros);
    }

    public String obtenerIMC() {
        double bmi = calcularMasaCorporal();
        if (bmi < 18.5) return "Bajo peso";
        else if (bmi <= 24.9) return "Normal";
        else if (bmi <= 29.9) return "Sobrepeso";
        else return "Obeso";
    }

    public String obtenerIMB() {
        return obtenerIMC();
    }

    public void obtenerdatosMedico() {
        this.nombre = JOptionPane.showInputDialog("Ingrese el nombre del médico:");
        this.apellido = JOptionPane.showInputDialog("Ingrese el apellido del médico:");
        this.sexo = JOptionPane.showInputDialog("Ingrese el sexo del médico:");

        this.dia = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el día de nacimiento del médico:"));
        this.mes = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el mes de nacimiento del médico:"));
        this.anio = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el año de nacimiento del médico:"));
        this.altura = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la altura del médico (cm):"));
        this.peso = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el peso del médico (kg):"));
    }

    public String detalleMedico() {
        double bmi = calcularMasaCorporal();
        StringBuilder str = new StringBuilder();
        str.append("Nombre del médico: ").append(this.nombre).append("\n");
        str.append("Apellido del médico: ").append(this.apellido).append("\n");
        str.append("Sexo del médico: ").append(this.sexo).append("\n");
        str.append("Fecha de nacimiento del médico: ")
                .append(this.dia).append("/").append(this.mes).append("/").append(this.anio).append("\n");
        str.append("Altura del médico: ").append(this.altura).append(" cm").append("\n");
        str.append("Peso del médico: ").append(this.peso).append(" kg").append("\n");
        str.append("BMI (IMC): ").append(String.format("%.1f", bmi))
                .append(" - Categoría: ").append(this.obtenerIMC()).append("\n");
        return str.toString();
    }

    public void calcularFrecuenciaCardiacaMaxima1(int dia, int mes, int anio) {
        LocalDate today = LocalDate.now();
        LocalDate birthDate = LocalDate.of(anio, mes, dia);
        int edad = Period.between(birthDate, today).getYears();

        int fcm = 220 - edad;
        double rangoMin = fcm * 0.50;
        double rangoMax = fcm * 0.85;

        String msg = "Edad: " + edad + " años\n" +
                "FC Máxima (aprox.): " + fcm + " p/min\n" +
                "Rango esperado (50% - 85%): " +
                String.format("%.0f", rangoMin) + " - " + String.format("%.0f", rangoMax) + " p/min";
        JOptionPane.showMessageDialog(null, msg);
    }
}
