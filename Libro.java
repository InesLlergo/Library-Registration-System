
import java.time.LocalDate;
import java.util.ArrayList;

//laboratorio 6- mejoras en el sistema: sistema de seguimiento del estado físico de los libros

public class Libro{
   private String titulo;
   private String autor;
   private String isbn;
   private int contadorPrestamos = 0;//mejora sugerida del laboratorio 7
   private int numPaginas;
   private boolean prestado;
   private int estadoFisico; //Agregamos el estado del libro para el historial de estado fisico
   
   //lista para historial fisico del libro
    private ArrayList <String> HistorialEstadoFisico = new ArrayList<>();

   //estados: nuevo, bueno, malo, regular, danado
    public static final int NUEVO = 0;
    public static final int BUENO = 1;
    public static final int MALO = 2;
    public static final int REGULAR = 3;
    public static final int DANADO = 4;

 public Libro(String titulo, String autor, String isbn, int numPaginas, int estadoFisico) {
    this.titulo = titulo;
    this.autor = autor;
    this.isbn = isbn;
    this.numPaginas = numPaginas;
    this.estadoFisico = estadoFisico; //inicializamos estado fisico
    this.prestado = false;
}
public Libro() { //en todos los libros se inicializa el estado fisico
    this.titulo = "Sin título";
    this.autor = "Desconocido";
    this.isbn = "0000000000000";
    this.numPaginas = 0;
    this.estadoFisico = NUEVO;
    this.prestado = false;
}

public Libro(String titulo, String autor) {
    this.titulo = titulo;
    this.autor = autor;
    this.isbn = "0000000000000";
    this.numPaginas = 0;
    this.estadoFisico = NUEVO;
}
public Libro(Libro otroLibro) {
    this.titulo = otroLibro.titulo;
    this.autor = otroLibro.autor;
    this.isbn = otroLibro.isbn;
    this.numPaginas = otroLibro.numPaginas;
    this.estadoFisico = otroLibro.estadoFisico;
    this.prestado = false;
}

  public void incrementarPrestamos() {
        contadorPrestamos++;
    }
    
    public int getContadorPrestamos() {
        return contadorPrestamos;
    }

public String getTitulo() {
    return titulo;
}
public void setTitulo(String titulo) {
    if (titulo != null && !titulo.trim().isEmpty()) {
        this.titulo = titulo;
    }
}
   //agregamos get ans set del estado fscico del libro 
public int getEstadoFisico() {
    return estadoFisico;
}
public void setEstadoFisico(int estadoFisico) {
    if (estadoFisico >= 0 && estadoFisico <= 4) {
        this.estadoFisico = estadoFisico;
    }
}


public String getAutor() {
    return autor;
}

public void setAutor(String autor) {
    if (autor != null && !autor.trim().isEmpty()) {
        this.autor = autor;
    }
}

public String getIsbn() {
    return isbn;
}
public void setIsbn(String isbn) {
    if (isbn != null && isbn.matches("\\d{13}")) {
        this.isbn = isbn;
    }
}

public int getNumPaginas() {
    return numPaginas;
}
public void setNumPaginas(int numPaginas) {
    if (numPaginas > 0) {
        this.numPaginas = numPaginas;
    }
}

public boolean isPrestado() {
    return prestado;
}
public void setPrestado(boolean prestado) {
    this.prestado = prestado;
}

public boolean prestarLibro() {
    if (!prestado) {
        prestado = true;
        return true;
    }
    return false;
}

public void devolverLibro() {
    prestado = false;
}
public String toString() {
    return "Libro: " + titulo + " por " + autor + 
           "\nISBN: " + isbn + 
           "\nPáginas: " + numPaginas +
           "\nEstado: " + prestado;
}

       public boolean verificarDisponibilidad() {
    return !prestado;
     }

    public void registrarDanio(String descripcion) {
    this.estadoFisico = DANADO;
    String registro = LocalDate.now() + " - DAÑO: " + descripcion;
    HistorialEstadoFisico.add(registro);
}

public void registrarMantenimiento(String descripcion) {
    this.estadoFisico = BUENO;
    String registro = LocalDate.now() + " - MANTENIMIENTO: " + descripcion;
    HistorialEstadoFisico.add(registro);
}

public String obtenerHistorialEstadoFisico() {
    StringBuilder sb = new StringBuilder();
    sb.append("Historial físico del libro: ").append(titulo).append("\n");
    for (String registro : HistorialEstadoFisico) {
        sb.append(registro).append("\n");
    }
    return sb.toString();
}
      public String getEstadoFisicoTexto() {
    switch (estadoFisico) {
        case NUEVO: 
        return "Nuevo";
        case BUENO: 
        return "Bueno";
        case REGULAR: 
        return "Regular";
        case MALO: 
        return "Malo";
        case DANADO: 
        return "Dañado";
        default: 
        return "Desconocido";
    }
}
     

}

