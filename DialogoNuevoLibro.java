import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DialogoNuevoLibro extends JDialog {
    private JTextField txtTitulo, txtAutor, txtISBN, txtEditorial;
    private JSpinner spnPaginas;
    private boolean guardadoExitoso = false;
    private Libro nuevoLibro;

    public DialogoNuevoLibro(Frame parent) {
        super(parent, "Nuevo Libro", true);
        inicializarComponentes();
        pack();
        setLocationRelativeTo(parent);
        setResizable(false);
    }

    private void inicializarComponentes() {
        setLayout(new GridLayout(7, 2, 10, 10));
        ((JPanel)getContentPane()).setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        add(new JLabel("Título:")); txtTitulo = new JTextField(20); add(txtTitulo);
        add(new JLabel("Autor:")); txtAutor = new JTextField(20); add(txtAutor);
        add(new JLabel("ISBN (13 dígitos):")); txtISBN = new JTextField(20); add(txtISBN);
        add(new JLabel("Editorial:")); txtEditorial = new JTextField(20); add(txtEditorial);
        add(new JLabel("Páginas:")); spnPaginas = new JSpinner(new SpinnerNumberModel(1, 1, 5000, 1)); add(spnPaginas);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.addActionListener(new BotonGuardar());
        add(btnGuardar);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(new BotonCancelar());
        add(btnCancelar);
    }

    private boolean validarCampos() {
        if (txtISBN.getText().trim().isEmpty() || txtTitulo.getText().trim().isEmpty() || 
            txtAutor.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Título, Autor e ISBN son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        String isbn = txtISBN.getText().trim().replace("-", "");
        if (isbn.length() != 13 || !isbn.matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "El ISBN debe tener exactamente 13 dígitos numéricos", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private void guardarLibro() {
        if (validarCampos()) {
            nuevoLibro = new Libro(
                txtTitulo.getText().trim(), 
                txtAutor.getText().trim(), 
                txtISBN.getText().trim(), 
                (int) spnPaginas.getValue(),
                Libro.NUEVO
            );

            guardadoExitoso = true;
            JOptionPane.showMessageDialog(this, "Libro guardado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        }
    }

    private class BotonGuardar implements ActionListener {
        public void actionPerformed(ActionEvent e) { guardarLibro(); }
    }

    private class BotonCancelar implements ActionListener {
        public void actionPerformed(ActionEvent e) { dispose(); }
    }

    public boolean isGuardadoExitoso() { return guardadoExitoso; }
    public Libro getLibro() { return nuevoLibro; }
}