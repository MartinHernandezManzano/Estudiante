public class Main {
    public static void main(String[] args) {

        //creamos un estudiante y vemos la info
        Estudiante estudiante1 = new Estudiante("Martín", 27, 9.75);
        estudiante1.mostrarInformacion();

        //trasteamos un poco con setters
        estudiante1.setNota(11);
        estudiante1.setNota(9.2);
        estudiante1.setEdad(23);

        //mostramos la info actualizada
        System.out.println("\nInformación actualizada: ");
        estudiante1.mostrarInformacion();
    }
}
