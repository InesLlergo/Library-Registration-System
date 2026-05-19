import java.awt.*;

public class GraficoEstadisticas extends Canvas {
    private int[] datos;

    public GraficoEstadisticas(int[] datos) {
        this.datos = datos;
    }

    @Override
    public void paint(Graphics g) {
        for (int i = 0; i < datos.length; i++) {
            g.setColor(Color.BLUE);
            g.fillRect(50 + (i*60), 200 - datos[i], 40, datos[i]);
        }
    }
}