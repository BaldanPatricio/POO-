package ar.edu.unlu.Libros;

public class libroConMasPags {

    public static void main(String[] args) {
        Libro libro1 = new Libro("El internado");
        Libro libro2 = new Libro("El cosmos");

        libro1.setAutor("Stephen King");
        libro1.setIsbn(1012);
        libro1.setNumPags(514);
        libro1.setCantTotal(11);
        libro1.setNumDisponibles(11);

        libro2.setAutor("Javier Santaolalla");
        libro2.setIsbn(1133);
        libro2.setNumPags(311);
        libro2.setCantTotal(4);
        libro2.setNumDisponibles(4);

        System.out.println("Libro 1: ");
        libro1.mostrarDescripcion();
        System.out.println("Libro 2: ");
        libro2.mostrarDescripcion();

    }


}
