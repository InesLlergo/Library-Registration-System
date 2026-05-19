import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DialogoUbicacion extends JDialog {
    private DiagramaBiblioteca diagrama;

    public DialogoUbicacion(JFrame parent, Libro libro) {
        super(parent, "Ubicación del Libro", true);
        setSize(800, 700);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        diagrama = new DiagramaBiblioteca();
        add(diagrama, BorderLayout.CENTER);

        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String isbn = libro.getIsbn();
        String ubicacionStr = isbn.substring(Math.max(0, isbn.length() - 3));
        int numLibrero = Integer.parseInt(ubicacionStr);
        diagrama.setLibroUbicacion(numLibrero);

        infoPanel.add(new JLabel("Título: " + libro.getTitulo()));
        infoPanel.add(new JLabel("ISBN: " + libro.getIsbn()));
        infoPanel.add(new JLabel("Número de Librero: " + numLibrero));
        add(infoPanel, BorderLayout.NORTH);

        JButton closeButton = new JButton("Cerrar");
        closeButton.addActionListener(e -> dispose());
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(closeButton);
        add(buttonPanel, BorderLayout.SOUTH);
        
        setVisible(true);
    }
}