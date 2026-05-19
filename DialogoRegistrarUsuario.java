import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DialogoRegistrarUsuario extends JDialog {
    private JTextField txtId;
    private JTextField txtNombre;
    private JTextField txtTelefono;
    private boolean guardadoExitoso = false;
    private Usuario usuarioCreado;

    public DialogoRegistrarUsuario(JFrame ventanaPadre) {
        super(ventanaPadre, "Registrar Nuevo Usuario", true);
        setSize(350, 200);
        setLocationRelativeTo(ventanaPadre);
        setLayout(new BorderLayout());

        JPanel pnlFormulario = new JPanel(new GridLayout(3, 2, 10, 15));
        pnlFormulario.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        pnlFormulario.add(new JLabel("ID / Matrícula:"));
        txtId = new JTextField();
        pnlFormulario.add(txtId);

        pnlFormulario.add(new JLabel("Nombre Completo:"));
        txtNombre = new JTextField();
        pnlFormulario.add(txtNombre);

        pnlFormulario.add(new JLabel("Teléfono:"));
        txtTelefono = new JTextField();
        pnlFormulario.add(txtTelefono);

        add(pnlFormulario, BorderLayout.CENTER);

        JPanel pnlBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnGuardar = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");

        btnGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(txtId.getText().isEmpty() || txtNombre.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(DialogoRegistrarUsuario.this, 
                        "El ID y Nombre son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(DialogoRegistrarUsuario.this, 
                        "¡Usuario registrado con éxito!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                    guardadoExitoso = true;
                    usuarioCreado = new Usuario(txtId.getText(), txtNombre.getText(), txtTelefono.getText());
                    dispose();
                }
                
            }
        });

        btnGuardar.addActionListener(e -> {
            if(!txtNombre.getText().isEmpty()) {
                this.usuarioCreado = new Usuario(txtId.getText(), txtNombre.getText(), txtTelefono.getText());
                this.guardadoExitoso = true; 
                dispose(); 
            }
        });

        btnCancelar.addActionListener(e -> dispose());

        pnlBotones.add(btnGuardar);
        pnlBotones.add(btnCancelar);
        add(pnlBotones, BorderLayout.SOUTH);
    }
    public Usuario getUsuario() {
        return usuarioCreado;
    }
    public boolean isGuardadoExitoso() {
        return guardadoExitoso;
    }
}