import java.time.LocalDate;
import java.util.*;

public class Biblioteca {
    private String nombre;
    private String ubicacion;
    
    private Set<Usuario> usuarios;
    private List<Libro> libros;
    private Map<String, Empleado> empleados;
    private List<Prestamo> historialPrestamos; 
    private List<Reserva> reservas;
    private Map<String, Integer> prestamosmensuales;

    public Biblioteca(String nombre, String ubicacion) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.usuarios = new HashSet<>();
        this.libros = new ArrayList<>();
        this.empleados = new HashMap<>();
        this.historialPrestamos = new ArrayList<>();
        this.reservas = new ArrayList<>();
        this.prestamosmensuales = new HashMap<>();
    }

    public String getNombre() { return nombre; }
    public String getUbicacion() { return ubicacion; }

    public void agregarLibro(Libro libro) {
        if (libro == null) return;
        for (Libro l : libros) {
            if (l.getIsbn().equals(libro.getIsbn())) {
                System.err.println("Error: El ISBN " + libro.getIsbn() + " ya existe.");
                return;
            }
        }
        libros.add(libro);
    }

    public boolean eliminarLibro(String isbn) {
        return libros.removeIf(l -> l.getIsbn().equals(isbn));
    }

    public List<Libro> buscarLibrosGeneral(String termino) {
        List<Libro> resultados = new ArrayList<>();
        String t = termino.toLowerCase();
        for (Libro l : libros) {
            if (l.getTitulo().toLowerCase().contains(t) || 
                l.getAutor().toLowerCase().contains(t) || 
                l.getIsbn().contains(t)) {
                resultados.add(l);
            }
        }
        return resultados;
    }

    public void agregarUsuario(Usuario usuario) {
        if (usuario != null) {
            usuarios.add(usuario);
        }
    }

    public Usuario buscarUsuarioPorId(String id) {
        for (Usuario u : usuarios) {
            if (u.getId().equals(id)) return u;
        }
        return null;
    }

    public void registrarPrestamo(Prestamo p) {
        if (p != null) {
            this.historialPrestamos.add(p);
            registrarPrestamoMensual();
        }
    }

    private void registrarPrestamoMensual() {
        LocalDate fecha = LocalDate.now();
        String mesKey = String.format("%d-%02d", fecha.getYear(), fecha.getMonthValue());
        prestamosmensuales.merge(mesKey, 1, Integer::sum);
    }

    public List<Usuario> getUsuarios() {
        return new ArrayList<>(this.usuarios);
    }

    public List<Libro> getLibros() {
        return this.libros;
    }

    public List<Prestamo> getHistorialGlobal() {
        return this.historialPrestamos;
    }

    public List<Libro> getLibrosDisponibles() {
        List<Libro> disponibles = new ArrayList<>();
        for (Libro libro : libros) {
            if (!libro.isPrestado()) disponibles.add(libro);
        }
        return disponibles;
    }

    public List<Libro> getLibrosPrestados() {
        List<Libro> prestados = new ArrayList<>();
        for (Libro libro : libros) {
            if (libro.isPrestado()) prestados.add(libro);
        }
        return prestados;
    }

    public void agregarEmpleado(Empleado empleado) {
        if (empleado != null) empleados.put(empleado.getId(), empleado);
    }

    public Empleado obtenerEmpleado(String id) {
        return empleados.get(id);
    }

    public boolean ReservarLibro(String isbn, String idu) {
        Libro lib = null;
        for (Libro l : libros) {
            if (l.getIsbn().equals(isbn)) {
                lib = l;
                break;
            }
        }
        Usuario user = buscarUsuarioPorId(idu);

        if (lib != null && user != null) {
            Reserva nuevaRes = new Reserva(user, lib, LocalDate.now());
            reservas.add(nuevaRes);
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Biblioteca: " + nombre + " (" + ubicacion + ")\n" +
               "Libros: " + libros.size() + " | Usuarios: " + usuarios.size();
    }
}