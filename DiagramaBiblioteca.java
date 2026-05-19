import java.awt.*;
import java.awt.geom.*;

public class DiagramaBiblioteca extends Canvas {
    private int libroUbicacion = -1;

    public void setLibroUbicacion(int ubicacion) {
        this.libroUbicacion = ubicacion;
        repaint();
    }

    @Override
    public void paint(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        g2d.setStroke(new BasicStroke(3.0f));
        g2d.setColor(new Color(180, 0, 0)); 
        g2d.drawRect(40, 40, 720, 520);

        GradientPaint gpEstantes = new GradientPaint(0, 0, new Color(222, 184, 135), 80, 0, new Color(180, 140, 100));
        g2d.setPaint(gpEstantes);
        
        g2d.fill(new Rectangle2D.Double(80, 100, 120, 60)); 
        g2d.fill(new Rectangle2D.Double(80, 200, 120, 60)); 
        g2d.fill(new Rectangle2D.Double(80, 300, 120, 60)); 
        g2d.fill(new Rectangle2D.Double(80, 400, 120, 60)); 

        g2d.fill(new Rectangle2D.Double(600, 100, 120, 60)); 
        g2d.fill(new Rectangle2D.Double(600, 200, 120, 60)); 
        g2d.fill(new Rectangle2D.Double(600, 300, 120, 60));
        g2d.fill(new Rectangle2D.Double(600, 400, 120, 60)); 

        g2d.setColor(Color.black);
        g2d.setFont(new Font("Arial", Font.BOLD, 12));
        g2d.drawString("100-200", 110, 135); g2d.drawString("201-300", 110, 235);
        g2d.drawString("301-400", 110, 335); g2d.drawString("401-500", 110, 435);
        g2d.drawString("501-600", 630, 135); g2d.drawString("601-700", 630, 235);
        g2d.drawString("701-800", 630, 335); g2d.drawString("801-900", 630, 435);

        int startX = 270; int startY = 110;
        Color terracota = Color.decode("#C76657"); 
        Color oliva = Color.decode("#C79E57"); 

        for(int row = 0; row < 4; row++) {
            for(int col = 0; col < 4; col++) {
                int x = startX + (col * 70);
                int y = startY + (row * 70);
                g2d.setColor(oliva);
                g2d.fill(new Rectangle2D.Float(x, y, 50, 50));
                g2d.setColor(terracota);
                g2d.draw(new Rectangle2D.Float(x, y, 50, 50));
                g2d.setColor(Color.black);
                int numC = row * 4 + col + 1;
                g2d.drawString("C" + numC, x + 18, y + 30);
            }
        }

        g2d.setColor(new Color(139, 69, 19, 180));
        for(int i=0; i<3; i++) {
            g2d.fill(new Ellipse2D.Float(278 + (i*100), 400, 40, 40));
            g2d.fill(new Ellipse2D.Float(278 + (i*100), 450, 40, 40));
        }
        g2d.setColor(Color.WHITE);
        for(int i=0; i<3; i++) {
            g2d.drawString("M"+(i+1), 290+(i*100), 425);
            g2d.drawString("M"+(i+4), 290+(i*100), 475);
        }

        GradientPaint gpMostrador = new GradientPaint(200, 60, new Color(139, 69, 19), 600, 85, new Color(101, 67, 33));
        g2d.setPaint(gpMostrador);
        g2d.fill(new Rectangle2D.Double(200, 60, 400, 25));
        g2d.setColor(Color.white);
        g2d.drawString("Recepción", 365, 75);

        g2d.setColor(Color.black);
        g2d.setFont(new Font("Arial", Font.BOLD, 14));
        g2d.drawString("Entrada", 370, 35);
        g2d.drawString("Área de Lectura", 360, 520);

        if (libroUbicacion != -1) {
            marcarUbicacion(g2d, libroUbicacion);
        }
    }

    private void marcarUbicacion(Graphics2D g2d, int num) {
        int x = 0, y = 0;
        if (num >= 100 && num <= 200) { x = 140; y = 130; }
        else if (num >= 201 && num <= 300) { x = 140; y = 230; }
        else if (num >= 301 && num <= 400) { x = 140; y = 330; }
        else if (num >= 401 && num <= 500) { x = 140; y = 430; }
        else if (num >= 501 && num <= 600) { x = 660; y = 130; }
        else if (num >= 601 && num <= 700) { x = 660; y = 230; }
        else if (num >= 701 && num <= 800) { x = 660; y = 330; }
        else if (num >= 801 && num <= 900) { x = 660; y = 430; }

        if (x != 0) {
            g2d.setColor(Color.RED);
            g2d.setStroke(new BasicStroke(4.0f));
            int sz = 25;
            g2d.drawLine(x - sz, y - sz, x + sz, y + sz);
            g2d.drawLine(x - sz, y + sz, x + sz, y - sz);
        }
    }
}