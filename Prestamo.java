import java.time.*;
import java.time.temporal.ChronoUnit;

public class Prestamo {
    private String id;
    private Usuario usuario;
    private Libro libro;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucionEsperada;
    private LocalDate fechaDevolucionReal;
    private int estado;

    public static final int ACTIVO = 0;
    public static final int DEVUELTO = 1;
    public static final int VENCIDO = 2; 

    public Prestamo(String id, Usuario usuario, Libro libro) {
        this.id = id;
        this.usuario = usuario;
        this.libro = libro;
        this.fechaPrestamo = LocalDate.now();
        this.fechaDevolucionEsperada = fechaPrestamo.plusDays(14);
        this.fechaDevolucionReal = null;
        this.estado = ACTIVO;
    }

    public String getId() { return id; }
    
    public Usuario getUsuario() { return new Usuario(usuario); }
    public Libro getLibro() { return new Libro(libro); }
    
    public LocalDate getFechaPrestamo() { return fechaPrestamo; }
    public LocalDate getFechaDevolucionEsperada() { return fechaDevolucionEsperada; }
    public LocalDate getFechaDevolucionReal() { return fechaDevolucionReal; }
    public int getEstado() { return estado; }

    public boolean registrarPrestamo() {
        if (libro.isPrestado()) {
            return false;
        }
        if (usuario.solicitarPrestamo(libro)) {
            estado = ACTIVO;
            return true;
        }
        return false;
    }

    public boolean procesarDevolucion() {
        if (estado == ACTIVO) {
            fechaDevolucionReal = LocalDate.now();
            libro.devolverLibro();
            if (usuario.devolverLibro(libro)) {  
                estado = DEVUELTO;
                return true;
            }
            libro.prestarLibro();
        }
        return false;
    }

    public void verificarEstado() {
        if (estado == ACTIVO && LocalDate.now().isAfter(fechaDevolucionEsperada)) {
            estado = VENCIDO;
            long diasVencidos = ChronoUnit.DAYS.between(fechaDevolucionEsperada, LocalDate.now());
            if(diasVencidos > 0) {
                double multaTotal = diasVencidos * 5.0; 
                Multa multa = new Multa(Multa.generarId(), id, multaTotal, Multa.PENDIENTE, LocalDate.now());
                this.usuario.agregarMulta(multa);    
            }
        }
    }

    public boolean extenderPrestamo(int dias) {
        if (estado == ACTIVO && !LocalDate.now().isAfter(fechaDevolucionEsperada)) {
            fechaDevolucionEsperada = fechaDevolucionEsperada.plusDays(dias);
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        String estadoStr = switch(estado) {
            case ACTIVO -> "ACTIVO";
            case DEVUELTO -> "DEVUELTO";
            case VENCIDO -> "VENCIDO";
            default -> "DESCONOCIDO";
        };
        
        return "Prestamo [ID=" + id + 
               ", Usuario=" + usuario.getNombre() +
               ", Libro=" + libro.getTitulo() +
               ", Estado=" + estadoStr + "]";
    }

    public String generarNotificacion() {
        long diasRestantes = ChronoUnit.DAYS.between(LocalDate.now(), fechaDevolucionEsperada);
        if (diasRestantes < 0) return "El libro '" + libro.getTitulo() + "' está vencido.";
        if (diasRestantes == 0) return "El libro '" + libro.getTitulo() + "' vence hoy.";
        if (diasRestantes <= 3) return "El libro '" + libro.getTitulo() + "' vence en " + diasRestantes + " día(s).";
        return "Sin notificaciones para '" + libro.getTitulo() + "'.";
    }
}