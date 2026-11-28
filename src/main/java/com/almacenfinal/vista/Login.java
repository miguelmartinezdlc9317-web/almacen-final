
package com.almacenfinal.vista;

import com.almacenfinal.dao.UsuarioDAO;
import com.almacenfinal.modelo.Usuario;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.security.GeneralSecurityException;
import java.sql.SQLException;

public class Login extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtPassword;

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    // Colores del sistema
    private final Color AZUL = new Color(37, 99, 235);
    private final Color OSCURO = new Color(30, 41, 59);
    private final Color FONDO = new Color(232, 240, 250);
    private final Color GRIS = new Color(100, 116, 139);

    // Constructor de la ventana
    public Login() {

        setTitle("AlmacenFinal | Inicio de sesión");
        setSize(580, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        // Fondo de la ventana
        JPanel fondo = new JPanel(new GridBagLayout());
        fondo.setBackground(FONDO);

        // Tarjeta principal
        JPanel tarjeta = new JPanel();
        tarjeta.setLayout(new BoxLayout(tarjeta, BoxLayout.Y_AXIS));
        tarjeta.setBackground(Color.WHITE);

        tarjeta.setBorder(
            BorderFactory.createCompoundBorder(
                new LineBorder(new Color(203, 213, 225), 1, true),
                new EmptyBorder(35, 40, 35, 40)
            )
        );

        tarjeta.setPreferredSize(new Dimension(450, 560));

        // Nombre del sistema
        JLabel nombreSistema = new JLabel("ALMACENFINAL");

        nombreSistema.setFont(
            new Font("Arial", Font.BOLD, 30)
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
        JLabel titulo = new JLabel("INICIAR SESIÓN");

        titulo.setFont(
            new Font("Arial", Font.BOLD, 23)
        );

        titulo.setForeground(OSCURO);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        tarjeta.add(nombreSistema);
        tarjeta.add(Box.createVerticalStrut(7));
        tarjeta.add(subtitulo);
        tarjeta.add(Box.createVerticalStrut(35));
        tarjeta.add(titulo);
        tarjeta.add(Box.createVerticalStrut(30));

        // Formulario
        JPanel formulario = new JPanel();
        formulario.setLayout(
            new BoxLayout(formulario, BoxLayout.Y_AXIS)
        );

        formulario.setBackground(Color.WHITE);
        formulario.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Nombre de usuario
        JLabel lblUsuario = crearEtiqueta("Nombre de usuario");

        txtUsuario = new JTextField();
        estilizarCampo(txtUsuario);

        formulario.add(lblUsuario);
        formulario.add(Box.createVerticalStrut(8));
        formulario.add(txtUsuario);

        formulario.add(Box.createVerticalStrut(25));

        // Contraseña
        JLabel lblPassword = crearEtiqueta("Contraseña");

        txtPassword = new JPasswordField();
        estilizarCampo(txtPassword);

        formulario.add(lblPassword);
        formulario.add(Box.createVerticalStrut(8));
        formulario.add(txtPassword);

        tarjeta.add(formulario);

        tarjeta.add(Box.createVerticalStrut(30));

        // Botón de iniciar sesión
        JButton btnEntrar = new JButton("INICIAR SESIÓN");

        estilizarBoton(btnEntrar, AZUL, Color.WHITE);

        btnEntrar.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnEntrar.setPreferredSize(new Dimension(350, 48));
        btnEntrar.setMaximumSize(new Dimension(350, 48));

        btnEntrar.addActionListener(e -> iniciarSesion());

        tarjeta.add(btnEntrar);

        tarjeta.add(Box.createVerticalStrut(15));

        // Botón de registro
        JButton btnRegistrarse = new JButton("Crear una cuenta");

        btnRegistrarse.setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        btnRegistrarse.setForeground(AZUL);
        btnRegistrarse.setBackground(Color.WHITE);
        btnRegistrarse.setBorderPainted(false);
        btnRegistrarse.setFocusPainted(false);
        btnRegistrarse.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        btnRegistrarse.setAlignmentX(Component.CENTER_ALIGNMENT);

        btnRegistrarse.addActionListener(e -> {
            setVisible(false);
            new Registro(this).setVisible(true);
        });

        tarjeta.add(btnRegistrarse);

        // Agregar tarjeta al fondo
        fondo.add(tarjeta);

        add(fondo);
    }

    // Crear etiquetas alineadas a la izquierda
    private JLabel crearEtiqueta(String texto) {

        JLabel etiqueta = new JLabel(texto);

        etiqueta.setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        etiqueta.setForeground(OSCURO);
        etiqueta.setAlignmentX(Component.LEFT_ALIGNMENT);

        etiqueta.setPreferredSize(new Dimension(350, 22));
        etiqueta.setMaximumSize(new Dimension(350, 22));

        return etiqueta;
    }

    // Estilizar las casillas de texto
    private void estilizarCampo(JTextField campo) {

        campo.setFont(
            new Font("Arial", Font.PLAIN, 16)
        );

        campo.setForeground(OSCURO);
        campo.setBackground(new Color(248, 250, 252));

        campo.setPreferredSize(new Dimension(350, 48));
        campo.setMinimumSize(new Dimension(350, 48));
        campo.setMaximumSize(new Dimension(350, 48));

        // Espacio interior para escribir cómodamente
        campo.setMargin(
            new Insets(10, 13, 10, 13)
        );

        campo.setBorder(
            BorderFactory.createCompoundBorder(
                new LineBorder(
                    new Color(148, 163, 184), 1, true
                ),
                new EmptyBorder(5, 10, 5, 10)
            )
        );

        campo.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // Estilo de los botones
    private void estilizarBoton(
        JButton boton,
        Color fondo,
        Color texto
    ) {

        boton.setFont(
            new Font("Arial", Font.BOLD, 14)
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

    // Método para iniciar sesión
    private void iniciarSesion() {

        String usuario = txtUsuario.getText().trim();

        String password = new String(
            txtPassword.getPassword()
        );

        // Validar campos vacíos
        if (usuario.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Debe ingresar su usuario y contraseña, "
                + "si no está registrado debe registrarse.",
                "Campos obligatorios",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        try {

            // Verificar usuario en SQL Server
            Usuario encontrado =
                usuarioDAO.iniciarSesion(usuario, password);

            if (encontrado != null) {

                JOptionPane.showMessageDialog(
                    this,
                    "Bienvenido, " + encontrado.getNombre(),
                    "Login correcto",
                    JOptionPane.INFORMATION_MESSAGE
                );

                // Cerrar Login
                dispose();

                // Abrir pantalla principal
                new Principal(encontrado).setVisible(true);

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Usuario o contraseña incorrectos.",
                    "Error de acceso",
                    JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (SQLException | GeneralSecurityException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Error al iniciar sesión: " + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
