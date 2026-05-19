import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;

public class DialogoListarUsuarios extends JDialog {
    private JTable tablaUsuarios;
    private DefaultTableModel modelo;
    private JTextField txtBuscar;
    private List<Usuario> listaOriginal; 

    public DialogoListarUsuarios(JFrame ventanaPadre, List<Usuario> listaUsuarios) {
        super(ventanaPadre, "Listado de Usuarios Registrados", true);
        this.listaOriginal = listaUsuarios; 
        
        setSize(600, 400);
        setLocationRelativeTo(ventanaPadre); 
        setLayout(new BorderLayout());

        JPanel pnlNorte = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtBuscar = new JTextField(20);
        JButton btnBuscar = new JButton("Buscar");
        
        pnlNorte.add(new JLabel("Buscar usuario (Nombre o ID):"));
        pnlNorte.add(txtBuscar);
        pnlNorte.add(btnBuscar);
        add(pnlNorte, BorderLayout.NORTH);

        String[] columnas = {"ID / Matrícula", "Nombre Completo", "Teléfono"};
        modelo = new DefaultTableModel(columnas, 0);
        tablaUsuarios = new JTable(modelo);
        add(new JScrollPane(tablaUsuarios), BorderLayout.CENTER);

        JPanel pnlSur = new JPanel();
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.addActionListener(e -> dispose());
        pnlSur.add(btnCerrar);
        add(pnlSur, BorderLayout.SOUTH);
        btnBuscar.addActionListener(e -> filtrar());

        txtBuscar.addActionListener(e -> filtrar());

        actualizarTabla(listaOriginal);
    }

    private void filtrar() {
        String texto = txtBuscar.getText().toLowerCase().trim();
        List<Usuario> filtrados = new ArrayList<>();

        for (Usuario u : listaOriginal) {
            if (u.getId().toLowerCase().contains(texto) || 
                u.getNombre().toLowerCase().contains(texto)) {
                filtrados.add(u);
            }
        }
        actualizarTabla(filtrados);
    }

    private void actualizarTabla(List<Usuario> lista) {
        modelo.setRowCount(0);
        for (Usuario u : lista) {
            modelo.addRow(new Object[]{u.getId(), u.getNombre(), u.getTelefono()});
        }
    }
}