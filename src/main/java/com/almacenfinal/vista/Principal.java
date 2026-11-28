
package com.almacenfinal.vista;

import com.almacenfinal.dao.UsuarioDAO;
import com.almacenfinal.modelo.Usuario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.SQLException;

public class Principal extends JFrame {

    private JTable tablaUsuarios;
    private DefaultTableModel modeloTabla;

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final Usuario usuarioSesion;

    // Constructor de la pantalla principal
    public Principal(Usuario usuarioSesion) {

        this.usuarioSesion = usuarioSesion;

        setTitle("AlmacenFinal - Panel Principal");
        setSize(950, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Panel principal
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBorder(
            BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );
        panel.setBackground(new Color(219, 234, 254));

        // Título
        JLabel titulo = new JLabel("USUARIOS REGISTRADOS");
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(new Color(30, 64, 175));

        // Mensaje de bienvenida
        JLabel bienvenida = new JLabel(
            "Bienvenido, " + this.usuarioSesion.getNombre()
        );
        bienvenida.setFont(new Font("Arial", Font.BOLD, 14));
        bienvenida.setForeground(new Color(37, 99, 235));

        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setOpaque(false);
        encabezado.add(titulo, BorderLayout.WEST);
        encabezado.add(bienvenida, BorderLayout.EAST);

        panel.add(encabezado, BorderLayout.NORTH);

        // Columnas de la tabla
        String[] columnas = {
            "ID",
            "Nombre",
            "Apellido",
            "Teléfono",
            "Correo electrónico",
            "Usuario"
        };

        modeloTabla = new DefaultTableModel(columnas, 0) {

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tablaUsuarios = new JTable(modeloTabla);
        tablaUsuarios.setRowHeight(34);
        tablaUsuarios.setFont(new Font("Arial", Font.PLAIN, 14));

        // Color general de la tabla
        tablaUsuarios.setBackground(Color.WHITE);
        tablaUsuarios.setForeground(new Color(30, 41, 59));
        tablaUsuarios.setGridColor(new Color(191, 219, 254));

        // Color al seleccionar una fila
        tablaUsuarios.setSelectionBackground(
            new Color(147, 197, 253)
        );
        tablaUsuarios.setSelectionForeground(
            new Color(30, 58, 138)
        );

        tablaUsuarios.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        // Colores alternos para las casillas
        tablaUsuarios.setDefaultRenderer(
            Object.class,
            new DefaultTableCellRenderer() {

                @Override
                public Component getTableCellRendererComponent(
                    JTable tabla,
                    Object valor,
                    boolean seleccionado,
                    boolean tieneFoco,
                    int fila,
                    int columna
                ) {

                    JLabel celda = (JLabel)
                        super.getTableCellRendererComponent(
                            tabla,
                            valor,
                            seleccionado,
                            tieneFoco,
                            fila,
                            columna
                        );

                    celda.setBorder(
                        new EmptyBorder(5, 10, 5, 10)
                    );

                    if (seleccionado) {

                        celda.setBackground(
                            new Color(147, 197, 253)
                        );

                        celda.setForeground(
                            new Color(30, 58, 138)
                        );

                    } else if (fila % 2 == 0) {

                        celda.setBackground(
                            new Color(239, 246, 255)
                        );

                        celda.setForeground(
                            new Color(30, 41, 59)
                        );

                    } else {

                        celda.setBackground(
                            new Color(219, 234, 254)
                        );

                        celda.setForeground(
                            new Color(30, 41, 59)
                        );
                    }

                    return celda;
                }
            }
        );

        // Encabezado de la tabla
        tablaUsuarios.getTableHeader().setBackground(
            new Color(30, 64, 175)
        );

        tablaUsuarios.getTableHeader().setForeground(Color.WHITE);

        tablaUsuarios.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        tablaUsuarios.getTableHeader().setOpaque(true);

        JScrollPane scroll = new JScrollPane(tablaUsuarios);

        // Color del espacio vacío de la tabla
        scroll.getViewport().setBackground(
            new Color(239, 246, 255)
        );

        scroll.setBorder(
            BorderFactory.createLineBorder(
                new Color(147, 197, 253), 1
            )
        );

        // Ocultar la columna ID
        tablaUsuarios.getColumnModel().getColumn(0).setMinWidth(0);
        tablaUsuarios.getColumnModel().getColumn(0).setMaxWidth(0);
        tablaUsuarios.getColumnModel().getColumn(0).setWidth(0);

        panel.add(scroll, BorderLayout.CENTER);

        // Panel de botones
        JPanel botones = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 15, 5)
        );

        botones.setOpaque(false);

        JButton btnNuevo = new JButton("NUEVO");
        JButton btnActualizar = new JButton("ACTUALIZAR");
        JButton btnEliminar = new JButton("ELIMINAR");
        JButton btnCerrar = new JButton("CERRAR SESIÓN");

        // Colores de los botones
        btnNuevo.setBackground(new Color(37, 99, 235));
        btnNuevo.setForeground(Color.WHITE);

        btnActualizar.setBackground(new Color(16, 185, 129));
        btnActualizar.setForeground(Color.WHITE);

        btnEliminar.setBackground(new Color(220, 38, 38));
        btnEliminar.setForeground(Color.WHITE);

        btnCerrar.setBackground(new Color(71, 85, 105));
        btnCerrar.setForeground(Color.WHITE);

        // Estilo de los botones
        JButton[] listaBotones = {
            btnNuevo,
            btnActualizar,
            btnEliminar,
            btnCerrar
        };

        for (JButton boton : listaBotones) {

            boton.setFont(new Font("Arial", Font.BOLD, 12));
            boton.setFocusPainted(false);
            boton.setBorderPainted(false);
            boton.setOpaque(true);
            boton.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
            );
        }

        botones.add(btnNuevo);
        botones.add(btnActualizar);
        botones.add(btnEliminar);
        botones.add(btnCerrar);

        panel.add(botones, BorderLayout.SOUTH);

        // Acciones de los botones
        btnNuevo.addActionListener(e -> abrirRegistro());

        btnActualizar.addActionListener(
            e -> actualizarUsuario()
        );

        btnEliminar.addActionListener(
            e -> eliminarUsuario()
        );

        btnCerrar.addActionListener(
            e -> cerrarSesion()
        );

        add(panel);

        // Cargar usuarios al abrir la pantalla
        cargarUsuarios();
    }

    // Mostrar todos los usuarios registrados
    private void cargarUsuarios() {

        modeloTabla.setRowCount(0);

        try {

            for (Usuario usuario : usuarioDAO.listar()) {

                modeloTabla.addRow(new Object[]{
                    usuario.getIdUser(),
                    usuario.getNombre(),
                    usuario.getApellido(),
                    usuario.getTelefono(),
                    usuario.getEmail(),
                    usuario.getUserName()
                });
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this,
                "Error al cargar usuarios: " + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Actualizar automáticamente la tabla
    public void recargarUsuarios() {
        cargarUsuarios();
    }

    // Abrir formulario para registrar un usuario
    private void abrirRegistro() {

        setVisible(false);

        new Registro(this).setVisible(true);
    }

    // Actualizar datos de un usuario
    private void actualizarUsuario() {

        int fila = tablaUsuarios.getSelectedRow();

        if (fila == -1) {

            JOptionPane.showMessageDialog(
                this,
                "Debe seleccionar un usuario.",
                "Atención",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int filaModelo =
            tablaUsuarios.convertRowIndexToModel(fila);

        int id = ((Number) modeloTabla.getValueAt(
            filaModelo, 0
        )).intValue();

        // Campos con los datos actuales
        JTextField txtNombre = new JTextField(
            modeloTabla.getValueAt(filaModelo, 1).toString()
        );

        JTextField txtApellido = new JTextField(
            modeloTabla.getValueAt(filaModelo, 2).toString()
        );

        JTextField txtTelefono = new JTextField(
            modeloTabla.getValueAt(filaModelo, 3).toString()
        );

        JTextField txtEmail = new JTextField(
            modeloTabla.getValueAt(filaModelo, 4).toString()
        );

        JTextField txtUsuario = new JTextField(
            modeloTabla.getValueAt(filaModelo, 5).toString()
        );

        // Formulario de actualización
        JPanel formulario = new JPanel(
            new GridLayout(5, 2, 8, 8)
        );

        formulario.add(new JLabel("Nombre:"));
        formulario.add(txtNombre);

        formulario.add(new JLabel("Apellido:"));
        formulario.add(txtApellido);

        formulario.add(new JLabel("Teléfono:"));
        formulario.add(txtTelefono);

        formulario.add(new JLabel("Correo:"));
        formulario.add(txtEmail);

        formulario.add(new JLabel("Usuario:"));
        formulario.add(txtUsuario);

        int opcion = JOptionPane.showConfirmDialog(
            this,
            formulario,
            "Actualizar usuario",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (opcion != JOptionPane.OK_OPTION) {
            return;
        }

        // Validar campos vacíos
        if (txtNombre.getText().trim().isEmpty()
                || txtApellido.getText().trim().isEmpty()
                || txtTelefono.getText().trim().isEmpty()
                || txtEmail.getText().trim().isEmpty()
                || txtUsuario.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Todos los campos son obligatorios."
            );

            return;
        }

        Usuario usuario = new Usuario(
            txtUsuario.getText().trim(),
            txtNombre.getText().trim(),
            txtApellido.getText().trim(),
            txtTelefono.getText().trim(),
            txtEmail.getText().trim(),
            ""
        );

        usuario.setIdUser(id);

        try {

            if (usuarioDAO.actualizar(usuario)) {

                JOptionPane.showMessageDialog(
                    this,
                    "Usuario actualizado correctamente.",
                    "Actualización exitosa",
                    JOptionPane.INFORMATION_MESSAGE
                );

                // Actualizar la tabla
                cargarUsuarios();
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this,
                "Error al actualizar: " + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Eliminar usuario
    private void eliminarUsuario() {

        int fila = tablaUsuarios.getSelectedRow();

        if (fila == -1) {

            JOptionPane.showMessageDialog(
                this,
                "Debe seleccionar un usuario.",
                "Atención",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int filaModelo =
            tablaUsuarios.convertRowIndexToModel(fila);

        int id = ((Number) modeloTabla.getValueAt(
            filaModelo, 0
        )).intValue();

        int opcion = JOptionPane.showConfirmDialog(
            this,
            "¿Está seguro de eliminar este usuario?",
            "Confirmar eliminación",
            JOptionPane.YES_NO_OPTION
        );

        if (opcion == JOptionPane.YES_OPTION) {

            try {

                if (usuarioDAO.eliminar(id)) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Usuario eliminado correctamente.",
                        "Eliminación exitosa",
                        JOptionPane.INFORMATION_MESSAGE
                    );

                    // Actualizar la tabla
                    cargarUsuarios();
                }

            } catch (SQLException e) {

                JOptionPane.showMessageDialog(
                    this,
                    "Error al eliminar: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    // Cerrar sesión
    private void cerrarSesion() {

        dispose();

        new Login().setVisible(true);
    }
}
