import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class DialogoEstadisticas extends JDialog {

    public DialogoEstadisticas(JFrame parent, List<Prestamo> prestamos) {
        super(parent, "Estadísticas Mensuales de Préstamos", true);
        setSize(450, 500); 
        setLayout(new BorderLayout());
        String[] columnas = {"Mes", "Cantidad de Préstamos"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
        
        String[] nombresMeses = {
            "", "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
            "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"
        };

        Map<Integer, Integer> conteoMeses = new HashMap<>();
        for (int i = 1; i <= 12; i++) {
            conteoMeses.put(i, 0);
        }

        if (prestamos != null) {
            for (Prestamo p : prestamos) {
                if (p.getFechaPrestamo() != null) {
                    int mesNum = p.getFechaPrestamo().getMonthValue();
                    conteoMeses.put(mesNum, conteoMeses.get(mesNum) + 1);
                }
            }
        }

        for (int i = 1; i <= 12; i++) {
            modelo.addRow(new Object[]{nombresMeses[i], conteoMeses.get(i)});
        }

        JTable tabla = new JTable(modelo);
        tabla.setFillsViewportHeight(true);
        tabla.setEnabled(false);
        
        JScrollPane scrollPane = new JScrollPane(tabla);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(scrollPane, BorderLayout.CENTER);

        // Botón de cierre
        JButton btnCerrar = new JButton("Cerrar Estadísticas");
        btnCerrar.addActionListener(e -> dispose());
        
        JPanel pnlBotones = new JPanel(new FlowLayout(FlowLayout.CENTER));
        pnlBotones.add(btnCerrar);
        add(pnlBotones, BorderLayout.SOUTH);

        setLocationRelativeTo(parent);
    }
}