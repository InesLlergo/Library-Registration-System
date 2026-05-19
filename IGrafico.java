import java.awt.*;

public interface IGrafico {
    void dibujar(Graphics2D g2d);
    void actualizarDatos(double[] datos);
    void setTitulo(String titulo);
}