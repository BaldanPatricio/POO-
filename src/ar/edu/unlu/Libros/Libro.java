package ar.edu.unlu.Libros;

public class Libro {
    private String titulo;
    private String autor;
    private int isbn;
    private int numPags;
    private int cantTotal;
    private int numDisponibles;
    private int numPrestados = 0;

    public Libro(String inputTitulo) {
        titulo = setTitulo(inputTitulo);
    }

    public String  setTitulo(String nuevoTitulo) {
        titulo = nuevoTitulo;
        return titulo;
    }

    public void  setAutor(String nuevoAutor) {
        autor = nuevoAutor;
    }

    public void  setIsbn(int nuevoIsbn) {
        isbn = nuevoIsbn;
    }

    public void  setNumPags(int nuevoNumPags) {
        numPags = nuevoNumPags;
    }

    public void setCantTotal(int nuevoCantTotal) {
        cantTotal = nuevoCantTotal;
    }

    public void  setNumDisponibles(int nuevoNumDisponibles) {
        numDisponibles = nuevoNumDisponibles; //Los prestado los calculo total - disponibles.
    }

    public void librosPrestados(){
        numPrestados = cantTotal -  numDisponibles;
    }

    public void prestar(){
        if (numDisponibles > 1){ // Se presta siempre que haya MAS de 1 ejemplar.
            numPrestados ++; // Se registra el libro prestado.
            numDisponibles --; // Hay un libro menos en stock.
        }else System.out.println("Prestado no disponible");
    }

    public void mostrarDescripcion(){
        System.out.printf("El libro %s, creado por %s.\n", titulo, autor);
        System.out.printf("Tiene %d cantidad de paginas.\n", numPags);
        System.out.printf("Quedan disponibles: %d ejemplares.\n", numDisponibles);
        System.out.printf("Se prestaron: %d ejemplares.\n", numPrestados);
    }


}
