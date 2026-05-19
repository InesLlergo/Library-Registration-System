  import java.time.*;

public class Multa {

    private String IDrecibo;
    private String id_prestamo;
    private double total;
    private int estado_multa; //0 pendiente, 1 pagada
    private LocalDate fechaEmision;

    private static int fc=0; //contador folio
   
    public static final int PENDIENTE=0;
    public static final int PAGADA=1;
       
    public Multa(String Id, String Id_prestamo,  double total, int estado, LocalDate fechaEmision) {
        this.IDrecibo = Id;
        this.id_prestamo = Id_prestamo;
        this.total = total;
        this.estado_multa = estado;
        this.fechaEmision = fechaEmision;
    }
        public LocalDate getFechaEmision() {
        return fechaEmision;     
        }
        public double getTotal() {
        return total;     
      }
        public void setFechaEmision(LocalDate fechaEmision) {
        this.fechaEmision = fechaEmision;     
        }
        public void setTotal(double total) {
        this.total = total;     
      }
        public int getEstado() {
        return estado_multa;
      }
        public void setEstado(int estado) {
        this.estado_multa = estado;
      }

        public String toStringRecibo() {
                    return "Folio del recibo: " + IDrecibo + "\n" +
                           "ID del préstamo: " + id_prestamo + "\n" +
                           "Total a pagar: $" + total + "\n" +
                           "Estado de la multa: " + (estado_multa == 0 ? "Pendiente" : "Pagada") + "\n" +
                           "Fecha de emisión: " + fechaEmision;
            }

            
        public static String generarId() {
           fc++;
        return "M" + String.format("%04d", fc);
        }




}
  