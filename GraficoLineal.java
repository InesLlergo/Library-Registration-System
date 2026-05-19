import java.awt.*;

public class GraficoLineal extends Canvas implements IGrafico {
    private double[] datos;

    public void dibujar(Graphics2D g2d) { /* Lógica de líneas */ }
    public void actualizarDatos(double[] d) { this.datos = d; repaint(); }
    public void setTitulo(String t) { }
}