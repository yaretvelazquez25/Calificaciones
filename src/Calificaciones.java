import java.util.Scanner;

public class Calificaciones {

    // Atributos
    private String nombre;
    private double[] califs; // arreglo de 5 calificaciones

    public Calificaciones(String nombre, double[] califs) {
        this.nombre = nombre;
        this.califs = califs;
    }
    public double calcularPromedio() {
        double suma = 0;
        for (double c : califs) {
            suma += c;
        }
        return suma / califs.length;
    }

    public char obtenerCalificacionFinal(double promedio) {
        if (promedio <= 50) {
            return 'F';
        } else if (promedio <= 60) {
            return 'E';
        } else if (promedio <= 70) {
            return 'D';
        } else if (promedio <= 80) {
            return 'C';
        } else if (promedio <= 90) {
            return 'B';
        } else { // 91 - 100
            return 'A';
        }
    }

    // c) Método para imprimir resultados
    public void imprimirResultados() {
        double promedio = calcularPromedio();
        char calFinal = obtenerCalificacionFinal(promedio);

        System.out.println("\n===== RESULTADOS =====");
        System.out.println("Nombre: " + nombre);

        for (int i = 0; i < califs.length; i++) {
            System.out.println("Materia " + (i + 1) + ": " + califs[i]);
        }

        System.out.println("Promedio: " + promedio);
        System.out.println("Calificación final: " + calFinal);
        System.out.println("======================");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el nombre del participante: ");
        String nombre = sc.nextLine();
        double[] califs = new double[5];
        for (int i = 0; i < 5; i++) {//Pedir 5 datos
            System.out.print("Ingrese la calificación de la materia " + (i + 1) + ": ");
            califs[i] = sc.nextDouble();
        }

        Calificaciones alumno = new Calificaciones(nombre, califs); // Crear objeto
        alumno.imprimirResultados();

        sc.close();
    }
}
