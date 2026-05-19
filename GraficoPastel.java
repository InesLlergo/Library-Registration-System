import java.awt.*;

public class GraficoPastel extends Canvas implements IGrafico {
    private double[] datos;

    public void dibujar(Graphics2D g2d) { 
    }
    public void actualizarDatos(double[] d) { this.datos = d; repaint(); }
    public void setTitulo(String t) { 
    }
}