
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Empleado extends Persona {
       private Queue<Prestamo> prestamosEnProceso;
    private List<Prestamo> historialPrestamos;
    private String numeroEmpleado;
    private String puesto;
    private double salario;
    private int turno;
    private static int contadorId = 0;

    public static final int MATUTINO = 0;
    public static final int VESPERTINO = 1;
    public static final int MIXTO = 2;

    // Horarios específicos
    private String horarioInicio;
    private String horarioFin;

    // Especialidad
    private String especialidad;

    // Niveles de autorización
    public static final int AUTORIZACION_BASICA = 1;
    public static final int AUTORIZACION_MEDIA  = 2;
    public static final int AUTORIZACION_ALTA   = 3;

    private int nivelAutorizacion;

    public Empleado(String nombre, String id, String numeroEmpleado, String puesto) {
        super(nombre, id);
        this.numeroEmpleado = numeroEmpleado;
        this.puesto = puesto;
        // Valores por defecto LAB 6
        this.horarioInicio = "08:00";
        this.horarioFin = "14:00";
        this.especialidad = "General";
        this.nivelAutorizacion = AUTORIZACION_BASICA;

               this.prestamosEnProceso = new LinkedList<>();
        this.historialPrestamos = new ArrayList<>();
    }

	 public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario > 0 ? salario : 0;
    }

    public int getTurno() {
        return turno;
    }

    public void setTurno(int turno) {
        this.turno = turno;
    }
	public Queue<Prestamo> getPrestamosEnProceso() {
		    return new LinkedList<>(prestamosEnProceso);
		}
		
		public List<Prestamo> getHistorialPrestamos() {
		    return new ArrayList<>(historialPrestamos);
		}

    	public String obtenerTipo() {
        return "Empleado";
    }
     public static String generarId() {
        contadorId++;
        return "P" + String.format("%04d", contadorId);
    }

   //mejora del lab 7

   public boolean procesarPrestamo(Libro libro, Usuario usuario) {
        if (libro != null && usuario != null && !libro.isPrestado()) {
            if (usuario.solicitarPrestamo(libro)) {
                Prestamo nuevoPrestamo = new Prestamo(generarId(), usuario, libro);
                prestamosEnProceso.offer(nuevoPrestamo);
                historialPrestamos.add(nuevoPrestamo);
                return true;
            }
        }
        return false;
    }
   
   //para la mejora del lab6 - agregar el ef del libro
    public boolean devolverPrestamo() {
        Prestamo prestamo = prestamosEnProceso.poll();
        return prestamo != null;
    }

    	public String toString() {
        return "Empleado [puesto=" + puesto + 
               ", salario=" + salario + 
               ", turno=" + turno + 
               ", prestamos activos=" + prestamosEnProceso.size() + 
               ", nombre=" + getNombre() + 
               ", id=" + getId() + "]";
    }
     //LABORATORIO 6 Mejoras del sistema

    // Registrar horarios específicos
    public String getHorarioInicio() {
        return horarioInicio;
    }

    public void setHorarioInicio(String horarioInicio) {
        this.horarioInicio = horarioInicio;
    }

    public String getHorarioFin() {
        return horarioFin;
    }

    public void setHorarioFin(String horarioFin) {
        this.horarioFin = horarioFin;
    }

    // Registrar especialidades
    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    // Niveles de autorización
    public int getNivelAutorizacion() {
        return nivelAutorizacion;
    }

    public void setNivelAutorizacion(int nivelAutorizacion) {
        if (nivelAutorizacion < AUTORIZACION_BASICA) {
            this.nivelAutorizacion = AUTORIZACION_BASICA;
        } else if (nivelAutorizacion > AUTORIZACION_ALTA) {
            this.nivelAutorizacion = AUTORIZACION_ALTA;
        } else {
            this.nivelAutorizacion = nivelAutorizacion;
        }
    }

    public boolean tieneAutorizacion(int requerida) {
        return this.nivelAutorizacion >= requerida;
    }

    public String getTurnoTexto() {
        if (turno == MATUTINO) return "Matutino";
        if (turno == VESPERTINO) return "Vespertino";
        if (turno == MIXTO) return "Mixto";
        return "No definido";
    }

    public String getHorarioTexto() {
        return horarioInicio + "-" + horarioFin;
    }
}