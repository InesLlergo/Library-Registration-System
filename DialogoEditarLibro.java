import javax.swing.*;
import java.awt.*;

public class DialogoEditarLibro extends JDialog {
    private JTextField txtTitulo, txtAutor, txtIsbn, txtPaginas;
    private boolean editadoExitoso = false;
    private Libro libroEditado;

    public DialogoEditarLibro(JFrame parent, Libro libro) {
        super(parent, "Editar Libro", true);
        setLayout(new GridLayout(5, 2, 10, 10));

        add(new JLabel(" Título:"));
        txtTitulo = new JTextField(libro.getTitulo());
        add(txtTitulo);

        add(new JLabel(" Autor:"));
        txtAutor = new JTextField(libro.getAutor());
        add(txtAutor);

        add(new JLabel(" ISBN (No editable):"));
        txtIsbn = new JTextField(libro.getIsbn());
        txtIsbn.setEditable(false); // El ISBN suele ser la llave única
        add(txtIsbn);

        add(new JLabel(" Páginas:"));
        txtPaginas = new JTextField(String.valueOf(libro.getNumPaginas()));
        add(txtPaginas);

        JButton btnGuardar = new JButton("Guardar Cambios");
        btnGuardar.addActionListener(e -> {
            try {
                // Actualizamos el objeto libro
                libro.setTitulo(txtTitulo.getText());
                libro.setAutor(txtAutor.getText());
                libro.setNumPaginas(Integer.parseInt(txtPaginas.getText()));
                
                editadoExitoso = true;
                dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Error en el número de páginas");
            }
        });

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(e -> dispose());

        add(btnGuardar);
        add(btnCancelar);

        pack();
        setLocationRelativeTo(parent);
    }

    public boolean isEditadoExitoso() { return editadoExitoso; }
}