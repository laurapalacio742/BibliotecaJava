public class Libro {
    String titulo;
    String autor;
    String codigo;
    boolean disponible = true;

    public Libro(String titulo, String autor, String codigo) {
        this.titulo = titulo;
        this.autor = autor;
        this.codigo = codigo;
    }

    public void mostrarDatos() {
        System.out.println("Titulo: " + titulo + ", Autor: " + autor + ", Codigo: " + codigo + ", Disponible: " + disponible);
    }

    public void marcarPrestado() {
        disponible = false;
    }

    public void marcarDisponible() {
        disponible = true;
    }
}
