import java.util.ArrayList;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Biblioteca {
    ArrayList<Libro> libros = new ArrayList<>();
    ArrayList<Usuario> usuarios = new ArrayList<>();

    class Prestamo {
        Libro libro;
        Usuario usuario;
        LocalDate fechaInicio;
        LocalDate fechaLimite;

        Prestamo(Libro l, Usuario u) {
            libro = l;
            usuario = u;
            fechaInicio = LocalDate.now();
            fechaLimite = fechaInicio.plusDays(7);
        }
    }

    ArrayList<Prestamo> prestamos = new ArrayList<>();

    public void registrarLibro(Libro libro) {
        libros.add(libro);
    }

    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void prestarLibro(String codigo, String idUsuario) {
        Libro libroEncontrado = null;
        for (Libro l : libros) {
            if (l.codigo.equals(codigo) && l.disponible) {
                libroEncontrado = l;
                break;
            }
        }
        Usuario usuarioEncontrado = null;
        for (Usuario u : usuarios) {
            if (u.idUsuario.equals(idUsuario)) {
                usuarioEncontrado = u;
                break;
            }
        }
        if (libroEncontrado != null && usuarioEncontrado != null && usuarioEncontrado.librosPrestados.size() < 3) {
            libroEncontrado.marcarPrestado();
            usuarioEncontrado.agregarPrestamo(libroEncontrado);
            prestamos.add(new Prestamo(libroEncontrado, usuarioEncontrado));
            System.out.println("Prestamo realizado.");
        } else {
            System.out.println("No se puede realizar el prestamo.");
        }
    }

    public void devolverLibro(String codigo, String idUsuario) {
        Prestamo prestamoEncontrado = null;
        for (Prestamo p : prestamos) {
            if (p.libro.codigo.equals(codigo) && p.usuario.idUsuario.equals(idUsuario)) {
                prestamoEncontrado = p;
                break;
            }
        }
        if (prestamoEncontrado != null) {
            prestamoEncontrado.libro.marcarDisponible();
            prestamoEncontrado.usuario.devolverLibro(prestamoEncontrado.libro);
            long diasRetraso = ChronoUnit.DAYS.between(prestamoEncontrado.fechaLimite, LocalDate.now());
            if (diasRetraso > 0) {
                System.out.println("Multa: $" + (diasRetraso * 500));
            } else {
                System.out.println("Devolucion sin multa.");
            }
            prestamos.remove(prestamoEncontrado);
        } else {
            System.out.println("No se encontro el prestamo.");
        }
    }

    public void mostrarLibrosDisponibles() {
        for (Libro l : libros) {
            if (l.disponible) {
                l.mostrarDatos();
            }
        }
    }

    public void mostrarUsuarios() {
        for (Usuario u : usuarios) {
            u.mostrarDatos();
        }
    }

    public void mostrarHistorialPrestamos() {
        for (Prestamo p : prestamos) {
            System.out.println("Libro: " + p.libro.titulo + ", Usuario: " + p.usuario.nombre + ", Fecha limite: " + p.fechaLimite);
        }
    }

    public void agregarLibro(Usuario libro) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'agregarLibro'");
    }
}
