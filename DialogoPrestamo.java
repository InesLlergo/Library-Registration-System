import javax.swing.*;
import java.awt.*;
import java.util.List;

public class DialogoPrestamo extends JDialog {
    private JComboBox<Usuario> comboUsuarios;
    private JComboBox<Libro> comboLibros;
    private boolean guardadoExitoso = false;
    private Prestamo prestamoGenerado;

    public DialogoPrestamo(JFrame parent, List<Usuario> usuarios, List<Libro> libros) {
        super(parent, "Registrar Nuevo Préstamo", true);
        setSize(400, 250);
        setLayout(new BorderLayout());
        setLocationRelativeTo(parent);

        JPanel pnlFormulario = new JPanel(new GridLayout(2, 2, 10, 20));
        pnlFormulario.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        pnlFormulario.add(new JLabel("Seleccionar Usuario:"));
        comboUsuarios = new JComboBox<>();
        for (Usuario u : usuarios) {
            comboUsuarios.addItem(u);
        }
        pnlFormulario.add(comboUsuarios);

        pnlFormulario.add(new JLabel("Seleccionar Libro:"));
        comboLibros = new JComboBox<>();
        for (Libro l : libros) {
            if (!l.isPrestado()) {
                comboLibros.addItem(l);
            }
        }
        pnlFormulario.add(comboLibros);

        add(pnlFormulario, BorderLayout.CENTER);

        JPanel pnlBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnPrestar = new JButton("Realizar Préstamo");
        JButton btnCancelar = new JButton("Cancelar");

        btnPrestar.addActionListener(e -> {
            Usuario u = (Usuario) comboUsuarios.getSelectedItem();
            Libro l = (Libro) comboLibros.getSelectedItem();

            if (u != null && l != null) {
                boolean exito = u.solicitarPrestamo(l);

                if (exito) {
                    String idGenerado = "PR-" + (System.currentTimeMillis() % 10000);
                    prestamoGenerado = new Prestamo(idGenerado, u, l);
                    
                    guardadoExitoso = true;
                    JOptionPane.showMessageDialog(this, "¡Préstamo registrado con éxito!");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, 
                        "No se pudo realizar el préstamo. Verifique multas o límite del usuario.", 
                        "Error de Validación", JOptionPane.WARNING_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Por favor, seleccione un usuario y un libro.");
            }
        });

        btnCancelar.addActionListener(e -> dispose());

        pnlBotones.add(btnPrestar);
        pnlBotones.add(btnCancelar);
        add(pnlBotones, BorderLayout.SOUTH);
    }

    public boolean isGuardadoExitoso() {
        return guardadoExitoso;
    }

    public Prestamo getPrestamo() {
        return prestamoGenerado;
    }
}