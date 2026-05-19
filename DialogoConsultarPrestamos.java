import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DialogoConsultarPrestamos extends JDialog {
    private JComboBox<Usuario> comboUsuarios;
    private JTable tablaPrestamos;
    private DefaultTableModel modeloTabla;

    public DialogoConsultarPrestamos(JFrame parent, List<Usuario> usuarios) {
        super(parent, "Consultar Préstamos por Usuario", true);
        setSize(600, 400);
        setLayout(new BorderLayout());

        JPanel pnlNorte = new JPanel(new FlowLayout());
        pnlNorte.add(new JLabel("Seleccione Usuario:"));
        
        comboUsuarios = new JComboBox<>();
        for (Usuario u : usuarios) {
            comboUsuarios.addItem(u);
        }
        
        comboUsuarios.addActionListener(e -> actualizarTabla());
        
        pnlNorte.add(comboUsuarios);
        add(pnlNorte, BorderLayout.NORTH);

        String[] columnas = {"Título del Libro", "Autor", "ISBN"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tablaPrestamos = new JTable(modeloTabla);
        tablaPrestamos.setEnabled(false);
        
        add(new JScrollPane(tablaPrestamos), BorderLayout.CENTER);

        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.addActionListener(e -> dispose());
        JPanel pnlSur = new JPanel();
        pnlSur.add(btnCerrar);
        add(pnlSur, BorderLayout.SOUTH);

        if (comboUsuarios.getItemCount() > 0) {
            actualizarTabla();
        }

        setLocationRelativeTo(parent);
    }

    private void actualizarTabla() {
        modeloTabla.setRowCount(0);
        Usuario seleccionado = (Usuario) comboUsuarios.getSelectedItem();
        
        if (seleccionado != null) {
            List<Libro> prestados = seleccionado.getLibrosPrestado();
            
            if (prestados != null) {
                for (Libro l : prestados) {
                    Object[] fila = { 
                        l.getTitulo(), 
                        l.getAutor(), 
                        l.getIsbn() 
                    };
                    modeloTabla.addRow(fila);
                }
            }
        }
    }
}