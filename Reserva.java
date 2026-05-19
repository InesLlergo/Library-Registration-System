import java.time.*;

public class Reserva {
     private Libro libro;
     private Usuario usuario;
     private LocalDate fecha_reserva;

     public Reserva(Usuario usuario,Libro libro, LocalDate fecha){
       this.libro=libro;
        this.usuario = usuario;
         this.fecha_reserva=fecha;
     }

     public Usuario getUsuario(){
        return this.usuario;
     }
      public Libro getLibro(){
        return this.libro;
      }
     public LocalDate getFecha(){
       return this.fecha_reserva;
     }
    
}
