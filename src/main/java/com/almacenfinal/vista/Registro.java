
package com.almacenfinal.vista;

import com.almacenfinal.dao.UsuarioDAO;
import com.almacenfinal.modelo.Usuario;
import com.almacenfinal.seguridad.PasswordUtil;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.security.GeneralSecurityException;
import java.sql.SQLException;
import java.util.Arrays;

public class Registro extends JFrame {

    private JTextField txtUsuario;
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtTelefono;
    private JTextField txtEmail;

    private JPasswordField txtPassword;
    private JPasswordField txtConfirmar;

    // Ventana desde la que se abrió el registro
    private final JFrame ventanaAnterior;

    // Acceso a la base de datos
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    // Colores del sistema
    private final Color AZUL = new Color(37, 99, 235);
    private final Color OSCURO = new Color(30, 41, 59);
    private final Color FONDO = new Color(232, 240, 250);
    private final Color GRIS = new Color(100, 116, 139);

    // Constructor
    public Registro(JFrame ventanaAnterior) {

        this.ventanaAnterior = ventanaAnterior;

        setTitle("AlmacenFinal | Registro de usuarios");
        setSize(580, 800);
        setLocationRelativeTo(ventanaAnterior);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        // Fondo de la ventana
        JPanel fondo = new JPanel(new GridBagLayout());
        fondo.setBackground(FONDO);

        // Tarjeta principal
        JPanel tarjeta = new JPanel();
        tarjeta.setLayout(
            new BoxLayout(tarjeta, BoxLayout.Y_AXIS)
        );

        tarjeta.setBackground(Color.WHITE);

        tarjeta.setBorder(
            BorderFactory.createCompoundBorder(
                new LineBorder(
                    new Color(203, 213, 225), 1, true
                ),
                new EmptyBorder(25, 40, 25, 40)
            )
        );

        tarjeta.setPreferredSize(new Dimension(460, 745));

        // Nombre del sistema
        JLabel nombreSistema = new JLabel("ALMACENFINAL");

        nombreSistema.setFont(
            new Font("Arial", Font.BOLD, 29)
        );

        nombreSistema.setForeground(AZUL);
        nombreSistema.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Subtítulo
        JLabel subtitulo = new JLabel(
            "Sistema de gestión de almacén"
        );

        subtitulo.setFont(
            new Font("Arial", Font.PLAIN, 14)
        );

        subtitulo.setForeground(GRIS);
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Título del formulario
        JLabel titulo = new JLabel("REGISTRO DE USUARIO");

        titulo.setFont(
            new Font("Arial", Font.BOLD, 22)
        );

        titulo.setForeground(OSCURO);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        tarjeta.add(nombreSistema);
        tarjeta.add(Box.createVerticalStrut(5));
        tarjeta.add(subtitulo);
        tarjeta.add(Box.createVerticalStrut(23));
        tarjeta.add(titulo);
        tarjeta.add(Box.createVerticalStrut(22));

        // Formulario
        JPanel formulario = new JPanel();

        formulario.setLayout(
            new BoxLayout(formulario, BoxLayout.Y_AXIS)
        );

        formulario.setBackground(Color.WHITE);
        formulario.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Crear los campos
        txtUsuario = new JTextField();
        txtNombre = new JTextField();
        txtApellido = new JTextField();
        txtTelefono = new JTextField();
        txtEmail = new JTextField();

        txtPassword = new JPasswordField();
        txtConfirmar = new JPasswordField();

        // Agregar campos al formulario
        agregarCampo(formulario, "Nombre de usuario", txtUsuario);

        agregarCampo(formulario, "Nombre", txtNombre);

        agregarCampo(formulario, "Apellido", txtApellido);

        agregarCampo(formulario, "Teléfono", txtTelefono);

        agregarCampo(formulario, "Correo electrónico", txtEmail);

        agregarCampo(formulario, "Contraseña", txtPassword);

        agregarCampo(
            formulario,
            "Confirmar contraseña",
            txtConfirmar
        );

        tarjeta.add(formulario);

        tarjeta.add(Box.createVerticalStrut(22));

        // Panel de botones
        JPanel botones = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 12, 0)
        );

        botones.setBackground(Color.WHITE);
        botones.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton btnRegistrar = new JButton("REGISTRAR");
        JButton btnCancelar = new JButton("CANCELAR");

        // Estilo del botón registrar
        estilizarBoton(
            btnRegistrar,
            AZUL,
            Color.WHITE
        );

        // Estilo del botón cancelar
        estilizarBoton(
            btnCancelar,
            new Color(219, 234, 254),
            new Color(30, 64, 175)
        );

        btnRegistrar.setPreferredSize(
            new Dimension(155, 44)
        );

        btnCancelar.setPreferredSize(
            new Dimension(155, 44)
        );

        botones.add(btnRegistrar);
        botones.add(btnCancelar);

        tarjeta.add(botones);

        // Acciones de los botones
        btnRegistrar.addActionListener(
            e -> registrarUsuario()
        );

        btnCancelar.addActionListener(
            e -> cancelarRegistro()
        );

        // Mostrar tarjeta
        fondo.add(tarjeta);

        add(fondo);
    }

    // Agregar una etiqueta y su campo correspondiente
    private void agregarCampo(
        JPanel formulario,
        String texto,
        JTextField campo
    ) {

        JLabel etiqueta = new JLabel(texto);

        etiqueta.setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        etiqueta.setForeground(OSCURO);
        etiqueta.setAlignmentX(Component.LEFT_ALIGNMENT);

        etiqueta.setPreferredSize(
            new Dimension(360, 20)
        );

        etiqueta.setMaximumSize(
            new Dimension(360, 20)
        );

        estilizarCampo(campo);

        formulario.add(etiqueta);
        formulario.add(Box.createVerticalStrut(5));
        formulario.add(campo);
        formulario.add(Box.createVerticalStrut(11));
    }

    // Estilizar los campos de texto
    private void estilizarCampo(JTextField campo) {

        campo.setFont(
            new Font("Arial", Font.PLAIN, 14)
        );

        campo.setForeground(OSCURO);
        campo.setBackground(new Color(248, 250, 252));

        campo.setPreferredSize(
            new Dimension(360, 38)
        );

        campo.setMinimumSize(
            new Dimension(360, 38)
        );

        campo.setMaximumSize(
            new Dimension(360, 38)
        );

        campo.setMargin(
            new Insets(8, 12, 8, 12)
        );

        campo.setBorder(
            BorderFactory.createCompoundBorder(
                new LineBorder(
                    new Color(148, 163, 184), 1, true
                ),
                new EmptyBorder(3, 8, 3, 8)
            )
        );

        campo.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // Estilizar botones
    private void estilizarBoton(
        JButton boton,
        Color fondo,
        Color texto
    ) {

        boton.setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        boton.setBackground(fondo);
        boton.setForeground(texto);
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setOpaque(true);

        boton.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );
    }

    // Método para registrar un usuario
    private void registrarUsuario() {

        // Obtener los datos del formulario
        String[] valores = {
            txtUsuario.getText().trim(),
            txtNombre.getText().trim(),
            txtApellido.getText().trim(),
            txtTelefono.getText().trim(),
            txtEmail.getText().trim()
        };

        String[] nombres = {
            "Nombre de usuario",
            "Nombre",
            "Apellido",
            "Teléfono",
            "Correo electrónico"
        };

        // Validar campos obligatorios
        for (int i = 0; i < valores.length; i++) {

            if (valores[i].isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "El campo " + nombres[i] + " es obligatorio.",
                    "Campo faltante",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }
        }

        // Obtener las contraseñas
        char[] password = txtPassword.getPassword();
        char[] confirmar = txtConfirmar.getPassword();

        try {

            // Validar contraseña vacía
            if (password.length == 0) {

                JOptionPane.showMessageDialog(
                    this,
                    "El campo Contraseña es obligatorio.",
                    "Campo faltante",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            // Validar confirmación vacía
            if (confirmar.length == 0) {

                JOptionPane.showMessageDialog(
                    this,
                    "El campo Confirmar contraseña es obligatorio.",
                    "Campo faltante",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            // Comprobar que las contraseñas coincidan
            if (!Arrays.equals(password, confirmar)) {

                JOptionPane.showMessageDialog(
                    this,
                    "Las contraseñas no coinciden.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            // Proteger la contraseña mediante hash
            String hash = PasswordUtil.hash(
                new String(password)
            );

            // Crear el objeto Usuario
            Usuario usuario = new Usuario(
                valores[0],
                valores[1],
                valores[2],
                valores[3],
                valores[4],
                hash
            );

            // Registrar el usuario en SQL Server
            boolean registrado = usuarioDAO.registrar(usuario);

            if (registrado) {

                JOptionPane.showMessageDialog(
                    this,
                    "Usuario registrado correctamente.",
                    "Registro exitoso",
                    JOptionPane.INFORMATION_MESSAGE
                );

                // Cerrar el formulario de registro
                dispose();

                // Volver a la ventana anterior
                ventanaAnterior.setVisible(true);

                // Actualizar la tabla si venimos de Principal
                if (ventanaAnterior instanceof Principal) {

                    ((Principal) ventanaAnterior).recargarUsuarios();
                }
            }

        } catch (GeneralSecurityException ex) {

            JOptionPane.showMessageDialog(
                this,
                "No se pudo proteger la contraseña: "
                    + ex.getMessage(),
                "Error de seguridad",
                JOptionPane.ERROR_MESSAGE
            );

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                this,
                "No se pudo registrar el usuario. "
                    + "Comprueba que el nombre de usuario "
                    + "o correo no estén duplicados.\n"
                    + ex.getMessage(),
                "Error de registro",
                JOptionPane.ERROR_MESSAGE
            );

        } finally {

            // Limpiar las contraseñas de memoria
            Arrays.fill(password, '\0');
            Arrays.fill(confirmar, '\0');
        }
    }

    // Cancelar el registro
    private void cancelarRegistro() {

        dispose();

        ventanaAnterior.setVisible(true);
    }
}
