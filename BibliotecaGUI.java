import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class BibliotecaGUI extends JFrame {
    private Biblioteca biblioteca;
    private JTable tablaLibros;
    private JTextField txtBusqueda;
    private JLabel lblEstado;

    public BibliotecaGUI() {
        biblioteca = new Biblioteca("Biblioteca Central", "Puebla, Puebla");
        
        configurarMenu();
        
        setTitle("Sistema de Biblioteca - " + biblioteca.getNombre());
        setSize(1200, 650); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        inicializarComponentes();
        llenaBase();
        setLocationRelativeTo(null);
    }

    private void configurarMenu() {
        JMenuBar barraMenu = new JMenuBar();

        JMenu menuUsuarios = new JMenu("Usuarios");
        JMenuItem itemRegistrarUsuario = new JMenuItem("Registrar Usuario...");
        JMenuItem itemListarUsuarios = new JMenuItem("Listar Usuarios");

        itemRegistrarUsuario.addActionListener(e -> {
            DialogoRegistrarUsuario dialogo = new DialogoRegistrarUsuario(this);
            dialogo.setVisible(true); 
            if(dialogo.isGuardadoExitoso()) {
                Usuario nuevo = dialogo.getUsuario(); 
                biblioteca.agregarUsuario(nuevo);      
                lblEstado.setText("Usuario " + nuevo.getNombre() + " registrado.");
            }
        });

        itemListarUsuarios.addActionListener(e -> {
            if (biblioteca.getUsuarios().isEmpty()) {
                JOptionPane.showMessageDialog(this, "No hay usuarios registrados.");
            } else {
                new DialogoListarUsuarios(this, biblioteca.getUsuarios()).setVisible(true);
            }
        });

        menuUsuarios.add(itemRegistrarUsuario);
        menuUsuarios.add(itemListarUsuarios);

        JMenu menuAyuda = new JMenu("Equipo");
        JMenuItem itemAcercaDe = new JMenuItem("Acerca de...");
        itemAcercaDe.addActionListener(evt -> {
            String mensaje = "Sistema de Gestión de Biblioteca v1.0\n\n"
                           + "Desarrollado por el equipo:\n"
                           + "• Istak Xochit González López\n"
                           + "• David Silva Ramírez\n"
                           + "• Norma Inés Llergo Sánchez";
            JOptionPane.showMessageDialog(this, mensaje, "Acerca de...", JOptionPane.INFORMATION_MESSAGE);
        });
        menuAyuda.add(itemAcercaDe);

        barraMenu.add(menuUsuarios);
        barraMenu.add(menuAyuda);
        this.setJMenuBar(barraMenu);
    }

    private void inicializarComponentes() {
        setLayout(new BorderLayout());
        
        JPanel pnlBusqueda = new JPanel();
        txtBusqueda = new JTextField(30);
        JButton btnBuscar = new JButton("Buscar");
        
        btnBuscar.addActionListener(e -> realizaBusquedaRapida());
        txtBusqueda.addActionListener(e -> realizaBusquedaRapida());
        
        pnlBusqueda.add(new JLabel("Buscar (Título/Autor/ISBN):"));
        pnlBusqueda.add(txtBusqueda);
        pnlBusqueda.add(btnBuscar);
        add(pnlBusqueda, BorderLayout.NORTH);

        String[] columnas = {"Título", "Autor", "ISBN", "Páginas", "Estado"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
        tablaLibros = new JTable(modelo);
        add(new JScrollPane(tablaLibros), BorderLayout.CENTER);

        JPanel pnlSurContenedor = new JPanel(new BorderLayout());
        JPanel panelBotonesAbajo = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        JButton btnNuevoLibro = new JButton("Nuevo Libro");
        btnNuevoLibro.addActionListener(new MostrarDialogoNuevo());
        
        JButton btnEditar = new JButton("Editar");
        btnEditar.addActionListener(e -> editarLibroSeleccionado());
        
        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.addActionListener(e -> eliminarLibroSeleccionado());
        
        JButton btnUbicar = new JButton("Ubicar Libro");
        btnUbicar.addActionListener(e -> verUbicacionSeleccionada());

        JButton btnPrestar = new JButton("Nuevo Préstamo");
        btnPrestar.addActionListener(e -> realizarNuevoPrestamo());

        JButton btnDevolver = new JButton("Devolución");
        btnDevolver.addActionListener(e -> devolverLibroSeleccionado());

        JButton btnConsultarP = new JButton("Consultar Préstamos");
        btnConsultarP.addActionListener(e -> {
            if (biblioteca.getUsuarios().isEmpty()) {
                JOptionPane.showMessageDialog(this, "No hay usuarios registrados.");
            } else {
                new DialogoConsultarPrestamos(this, biblioteca.getUsuarios()).setVisible(true);
            }
        });

        JButton btnStats = new JButton("Estadísticas");
        btnStats.addActionListener(e -> {
            new DialogoEstadisticas(this, biblioteca.getHistorialGlobal()).setVisible(true);
        });

        panelBotonesAbajo.add(btnNuevoLibro);
        panelBotonesAbajo.add(btnEditar);
        panelBotonesAbajo.add(btnEliminar);
        panelBotonesAbajo.add(btnUbicar);
        panelBotonesAbajo.add(btnPrestar);
        panelBotonesAbajo.add(btnDevolver);
        panelBotonesAbajo.add(btnConsultarP);
        panelBotonesAbajo.add(btnStats);

        lblEstado = new JLabel("Listo");
        lblEstado.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 5)); 
        
        pnlSurContenedor.add(panelBotonesAbajo, BorderLayout.CENTER);
        pnlSurContenedor.add(lblEstado, BorderLayout.SOUTH);

        add(pnlSurContenedor, BorderLayout.SOUTH);
    }

    private void realizaBusquedaRapida() {
        String termino = txtBusqueda.getText().trim();
        if (!termino.isEmpty()) {
            List<Libro> resultados = biblioteca.buscarLibrosGeneral(termino);
            actualizarTablaLibros(resultados);
            lblEstado.setText("Resultados encontrados: " + resultados.size());
        } else {
            actualizarTablaLibros(biblioteca.getLibros());
            lblEstado.setText("Mostrando todo el catálogo.");
        }
    }

    private void realizarNuevoPrestamo() {
        if (biblioteca.getUsuarios().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Primero debe registrar al menos un usuario.");
            return;
        }
        DialogoPrestamo diag = new DialogoPrestamo(this, biblioteca.getUsuarios(), biblioteca.getLibros());
        diag.setVisible(true);
        if (diag.isGuardadoExitoso()) {
            biblioteca.registrarPrestamo(diag.getPrestamo());
            actualizarTablaLibros(biblioteca.getLibros()); 
            lblEstado.setText("Préstamo registrado con éxito.");
        }
    }

    private void devolverLibroSeleccionado() {
        int fila = tablaLibros.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione el libro que desea devolver.");
            return;
        }

        String isbn = (String) tablaLibros.getValueAt(fila, 2);
        String estadoLabel = (String) tablaLibros.getValueAt(fila, 4);

        if (!estadoLabel.equals("Prestado")) {
            JOptionPane.showMessageDialog(this, "Este libro no se encuentra bajo préstamo.");
            return;
        }

        Libro libro = buscarLibroPorIsbn(isbn);
        if (libro != null) {
            int respuesta = JOptionPane.showConfirmDialog(this, "¿La devolución es tardía? (Aplicar multa)", 
                "Verificación de Retraso", JOptionPane.YES_NO_OPTION);
            
            if (respuesta == JOptionPane.YES_OPTION) {
                Multa m = new Multa("MULT-" + System.currentTimeMillis() % 1000, isbn, 50.0, Multa.PENDIENTE, java.time.LocalDate.now());
                JOptionPane.showMessageDialog(this, "Se ha generado una multa de $50.00", "Multa", JOptionPane.WARNING_MESSAGE);
            }
            
            libro.setPrestado(false);
            actualizarTablaLibros(biblioteca.getLibros());
            lblEstado.setText("Libro '" + libro.getTitulo() + "' devuelto.");
        }
    }

    private void eliminarLibroSeleccionado() {
        int fila = tablaLibros.getSelectedRow();
        if (fila == -1) return;
        
        String isbn = (String) tablaLibros.getValueAt(fila, 2);
        String titulo = (String) tablaLibros.getValueAt(fila, 0);
        
        int confirmar = JOptionPane.showConfirmDialog(this, "¿Desea eliminar " + titulo + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirmar == JOptionPane.YES_OPTION) {
            if (biblioteca.eliminarLibro(isbn)) {
                actualizarTablaLibros(biblioteca.getLibros());
                lblEstado.setText("Libro eliminado del sistema.");
            }
        }
    }

    private void editarLibroSeleccionado() {
        int fila = tablaLibros.getSelectedRow();
        if (fila == -1) return;
        
        String isbn = (String) tablaLibros.getValueAt(fila, 2);
        Libro seleccionado = buscarLibroPorIsbn(isbn);

        if (seleccionado != null) {
            DialogoEditarLibro diag = new DialogoEditarLibro(this, seleccionado);
            diag.setVisible(true);
            if (diag.isEditadoExitoso()) {
                actualizarTablaLibros(biblioteca.getLibros());
                lblEstado.setText("Información del libro actualizada.");
            }
        }
    }

    private Libro buscarLibroPorIsbn(String isbn) {
        for (Libro l : biblioteca.getLibros()) {
            if (l.getIsbn().equals(isbn)) return l;
        }
        return null;
    }

    private void llenaBase() {
        biblioteca.agregarLibro(new Libro("Don Quijote", "Miguel de Cervantes", "1234567890123", 863, Libro.NUEVO));
        biblioteca.agregarLibro(new Libro("El Principito", "Antoine de Saint-Exupéry", "9876543210987", 96, Libro.NUEVO));
        biblioteca.agregarLibro(new Libro("Cien Años de Soledad", "Gabriel García Márquez", "1112223334445", 471, Libro.NUEVO));
        actualizarTablaLibros(biblioteca.getLibros());
    }

    private void actualizarTablaLibros(List<Libro> lista) {
        DefaultTableModel modelo = (DefaultTableModel) tablaLibros.getModel();
        modelo.setRowCount(0);
        for (Libro l : lista) {
            Object[] fila = {
                l.getTitulo(), l.getAutor(), l.getIsbn(), l.getNumPaginas(), 
                l.isPrestado() ? "Prestado" : "Disponible"
            };
            modelo.addRow(fila);
        }
    }

    private void verUbicacionSeleccionada() {
        int fila = tablaLibros.getSelectedRow();
        if (fila != -1) {
            String isbn = (String) tablaLibros.getValueAt(fila, 2);
            Libro seleccionado = buscarLibroPorIsbn(isbn);
            if (seleccionado != null) new DialogoUbicacion(this, seleccionado).setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un libro para ver su ubicación física.");
        }
    }

    private class MostrarDialogoNuevo implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            DialogoNuevoLibro diag = new DialogoNuevoLibro(BibliotecaGUI.this);
            diag.setVisible(true);
            if (diag.isGuardadoExitoso()) {
                biblioteca.agregarLibro(diag.getLibro());
                actualizarTablaLibros(biblioteca.getLibros());
                lblEstado.setText("Nuevo libro agregado al catálogo.");
            }
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) { e.printStackTrace(); }
        
        SwingUtilities.invokeLater(() -> new BibliotecaGUI().setVisible(true));  
    }
}