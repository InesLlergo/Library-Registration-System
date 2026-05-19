import java.util.*;

public class Usuario extends Persona {
    private List<Libro> librosPrestados;
    private Set<String> historialPrestamos;
    private int limitePrestamo; 
    private String idiomaPreferido;
    private String formatoPreferido;
    private Set<String> generosFavoritos;
    private ArrayList<Multa> multas;
    private Set<Usuario> usuarios;
    private String telefono; 

    public Usuario(String id, String nombre, String telefono) {
        super(nombre, id); 
        this.telefono = telefono;
        this.limitePrestamo = 5;
        this.librosPrestados = new ArrayList<>();
        this.historialPrestamos = new HashSet<>();
        this.idiomaPreferido = "Español";
        this.formatoPreferido = "Físico";
        this.generosFavoritos = new HashSet<>();
        this.multas = new ArrayList<>();
    }

    public Usuario(String nombre, String id) {
        super(nombre, id);
        this.limitePrestamo = 5;
        this.librosPrestados = new ArrayList<>();
        this.historialPrestamos = new HashSet<>();
        this.idiomaPreferido = "Español";
        this.formatoPreferido = "Físico";
        this.generosFavoritos = new HashSet<>();
        this.multas = new ArrayList<>();
    }

    public Usuario(String nombre, String id, int limitePrestamo) {
        super(nombre, id);
        this.librosPrestados = new ArrayList<>();
        setLimitePrestamo(limitePrestamo);
        this.idiomaPreferido = "Español";
        this.formatoPreferido = "Físico";
        this.generosFavoritos = new HashSet<>();
        this.multas = new ArrayList<>();
    }

    public Usuario(Usuario usuario) {
        super(usuario.getNombre(), usuario.getId());
        this.limitePrestamo = usuario.limitePrestamo;
        this.idiomaPreferido = usuario.idiomaPreferido;
        this.formatoPreferido = usuario.formatoPreferido;
        this.generosFavoritos = new HashSet<>(usuario.generosFavoritos);
        this.telefono = usuario.getTelefono(); // Copiar teléfono

        this.librosPrestados = new ArrayList<>();
        for (Libro l : usuario.librosPrestados) {
            this.librosPrestados.add(new Libro(l));
        }
        this.multas = new ArrayList<>(usuario.multas);
    } 

    public boolean solicitarPrestamo(Libro libro) {
        if (libro == null) throw new IllegalArgumentException("Libro no puede ser null");
        if (Multa_Pendiente()) {
            System.out.println("No puedes solicitar un préstamo debido a multas pendientes.");
            return false;
        }
        if (librosPrestados.size() >= limitePrestamo) {
            System.out.println("No puedes solicitar más préstamos: alcanzaste tu límite (" + limitePrestamo + ").");
            return false;
        }
        if (!libro.isPrestado()) {
            if (libro.prestarLibro()) {
                librosPrestados.add(libro);
                historialPrestamos.add(libro.getIsbn()); 
                return true;
            }
        }
        return false;
    }

    public boolean devolverLibro(Libro libro) {    
        if (libro == null) throw new IllegalArgumentException("Libro no puede ser null");  
        if (librosPrestados.contains(libro)) {
            libro.devolverLibro();
            librosPrestados.remove(libro);
            return true;
        }
        return false;
    }

    public boolean devolverUltimoLibro() {
        if (!librosPrestados.isEmpty()) {
            Libro ultimo = librosPrestados.get(librosPrestados.size() - 1);
            ultimo.devolverLibro();
            librosPrestados.remove(librosPrestados.size() - 1);
            return true;
        }
        return false;
    }
     
    public Libro getLibrosPrestados() {
        try {
            if (librosPrestados == null) throw new IllegalStateException("La lista de libros prestados no está inicializada");
            if (librosPrestados.isEmpty()) return null;
            return new Libro(librosPrestados.get(0));
        } catch (IndexOutOfBoundsException e) {
            throw new IllegalStateException("Error al acceder a la lista de libros prestados", e);
        }
    }
    
    public List<Libro> getLibrosPrestado() {
        return new ArrayList<>(librosPrestados);
    }
    
    public int getCantidadPrestados() {
        return librosPrestados.size();
    }

    public String obtenerTipo() {
        return "Usuario";
    }

    public void agregarMulta(Multa multa) {
        if (multa != null) multas.add(multa);
    }

    public boolean Multa_Pendiente() {
        for (Multa multa : multas) {
            if (multa.getEstado() == Multa.PENDIENTE) return true;
        }
        return false;
    }

    public ArrayList<Multa> getMultas() {
        return new ArrayList<>(multas);
    }

    public int getLimitePrestamo() {
        return limitePrestamo;
    }

    public void setLimitePrestamo(int limitePrestamo) {
        if (limitePrestamo < 1) throw new IllegalArgumentException("El límite de préstamo debe ser >= 1.");
        this.limitePrestamo = limitePrestamo;
    }

    public String getIdiomaPreferido() {
        return idiomaPreferido;
    }

    public void setIdiomaPreferido(String idiomaPreferido) {
        this.idiomaPreferido = idiomaPreferido;
    }

    public String getFormatoPreferido() {
        return formatoPreferido;
    }

    public void setFormatoPreferido(String formatoPreferido) {
        this.formatoPreferido = formatoPreferido;
    }

    public Set<String> getGenerosFavoritos() {
        return new HashSet<>(generosFavoritos);
    }

    public void agregarGeneroFavorito(String genero) {
        if (genero != null && !genero.trim().isEmpty()) generosFavoritos.add(genero.trim());
    }

    public void quitarGeneroFavorito(String genero) {
        if (genero != null) generosFavoritos.remove(genero.trim());
    }

    public boolean leGustaGenero(String genero) {
        if (genero == null) return false;
        return generosFavoritos.contains(genero.trim());
    }

    public Set<String> getHistorialPrestamos() {
        return new HashSet<>(historialPrestamos);
    }

    // --- NUEVO GETTER PARA TELÉFONO ---
    public String getTelefono() {
        return telefono;
    }

    public String toString() {
        String cad = "ID: " + getId() + ", " + "Nombre: " + getNombre() + ". ";
        if (librosPrestados.size() > 0)
            cad += "Tiene en préstamo " + librosPrestados.size() + " libros.";
        else
            cad += "No tiene en préstamo un libro.";
        return cad;
    }
}