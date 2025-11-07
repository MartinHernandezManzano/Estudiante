public class Estudiante {

    //atributos privados
    private String nombre;
    private int edad;
    private double nota;

        //constructor
    public Estudiante(String nombre, int edad, double nota) {
        this.nombre = nombre;
        this.edad = edad;
        this.nota = nota;
    }

    //getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getNota() {
        return nota;
    }
    //validamos que la nota esté entre 0 y 10
    public void setNota(double nota) {
        if (nota >= 0 && nota <=10){
            this.nota = nota;
        }else{
            System.out.println("\nLa nota debe estar entre 0 y 10");
        }
    }

    //method para ver información
    public void mostrarInformacion(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Nota: " + nota);
    }
}
