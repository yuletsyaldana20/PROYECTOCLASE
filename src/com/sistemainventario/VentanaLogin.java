package com.sistemaRegiUnic;

import javax.swing.*;
import java.awt.*;

public class VentanaLogin {
    public static void main(String[] args) {
        // Primero cargamos los usuarios y productos iniciales en memoria
        DatosSistema.cargarDatosIniciales();
        // Luego abrimos la ventana de Login en el hilo gráfico de Swing (EDT)
        SwingUtilities.invokeLater(() -> {
            mostrarVentanaLogin();
        });
    }

    public static void mostrarVentanaLogin() {
        // 1. Crear y configurar la ventana principal del Login
        JFrame ventana = new JFrame("Sistema de Inventario - Inicio de Sesión");
        ventana.setSize(450, 360);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);
        ventana.setResizable(false);

        // 2. Panel principal con BorderLayout y márgenes internos
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 15));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        // 3. Zona NORTH: Título y subtítulo
        JPanel panelTitulo = new JPanel(new GridLayout(2, 1, 0, 4));
        JLabel lblTitulo = new JLabel("INICIO DE SESIÓN", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setForeground(new Color(27, 54, 93));
        JLabel lblSubtitulo = new JLabel("Sistema de Inventario · FESC", SwingConstants.CENTER);
        lblSubtitulo.setFont(new Font("Arial", Font.PLAIN, 13));
        lblSubtitulo.setForeground(Color.DARK_GRAY);
        panelTitulo.add(lblTitulo);
        panelTitulo.add(lblSubtitulo);

        // 4. Zona CENTER: Formulario de usuario, contraseña y control de intentos
        JPanel panelFormulario = new JPanel(new GridLayout(4, 2, 10, 12));
        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setFont(new Font("Arial", Font.BOLD, 13));
        JTextField txtUsuario = new JTextField();

        JLabel lblClave = new JLabel("Contraseña:");
        lblClave.setFont(new Font("Arial", Font.BOLD, 13));
        JPasswordField txtClave = new JPasswordField();
        char caracterOculto = txtClave.getEchoChar();

        JLabel lblVacio = new JLabel("");
        JCheckBox chkMostrarClave = new JCheckBox("Mostrar contraseña");

        JLabel lblEstado = new JLabel("Seguridad:");
        lblEstado.setFont(new Font("Arial", Font.BOLD, 12));
        JLabel lblIntentos = new JLabel("Intentos disponibles: 3");
        lblIntentos.setForeground(new Color(180, 83, 9));

        panelFormulario.add(lblUsuario);
        panelFormulario.add(txtUsuario);
        panelFormulario.add(lblClave);
        panelFormulario.add(txtClave);
        panelFormulario.add(lblVacio);
        panelFormulario.add(chkMostrarClave);
        panelFormulario.add(lblEstado);
        panelFormulario.add(lblIntentos);

        // 5. Zona SOUTH: Botones de Limpiar e Ingresar
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        JButton btnLimpiar = new JButton("Limpiar");
        JButton btnIngresar = new JButton("Ingresar");
        btnIngresar.setBackground(new Color(29, 78, 216));
        btnIngresar.setForeground(Color.WHITE);
        btnIngresar.setFont(new Font("Arial", Font.BOLD, 13));

        panelBotones.add(btnLimpiar);
        panelBotones.add(btnIngresar);

        // Permitir presionar la tecla Enter para iniciar sesión
        ventana.getRootPane().setDefaultButton(btnIngresar);

        // Contador de intentos fallidos (arreglo de 1 posición para usar en lambda)
        final int[] intentosFallidos = {0};

        // 6. Evento del checkbox para mostrar u ocultar la contraseña
        chkMostrarClave.addActionListener(e -> {
            if (chkMostrarClave.isSelected()) {
                txtClave.setEchoChar((char) 0);
            } else {
                txtClave.setEchoChar(caracterOculto);
            }
        });

        // 7. Evento del botón Limpiar
        btnLimpiar.addActionListener(e -> {
            txtUsuario.setText("");
            txtClave.setText("");
            txtUsuario.requestFocusInWindow();
        });

        // 8. Evento del botón Ingresar
        btnIngresar.addActionListener(e -> {
            String usuario = txtUsuario.getText().trim();
            String clave = new String(txtClave.getPassword()).trim();

            if (usuario.isEmpty() || clave.isEmpty()) {
                JOptionPane.showMessageDialog(
                        ventana,
                        "Debe escribir su usuario y su contraseña.",
                        "Campos obligatorios",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            int indice = DatosSistema.validarLogin(usuario, clave);

            if (indice != -1) {
                String nombreCompleto = DatosSistema.nombres[indice];
                String rol = DatosSistema.roles[indice];
                JOptionPane.showMessageDialog(
                        ventana,
                        "¡Bienvenido(a), " + nombreCompleto + "!\nRol asignado: " + rol,
                        "Acceso concedido",
                        JOptionPane.INFORMATION_MESSAGE
                );
                // Cerrar SOLO la ventana de Login (sin apagar el programa)
                ventana.dispose();
                // Abrir el Panel Administrativo pasándole los datos y el rol
                PanelAdministrativo.mostrarPanel(usuario, nombreCompleto, rol);
            } else {
                intentosFallidos[0]++;
                int restantes = 3 - intentosFallidos[0];
                lblIntentos.setText("Intentos disponibles: " + restantes);

                if (restantes > 0) {
                    JOptionPane.showMessageDialog(
                            ventana,
                            "Usuario o contraseña incorrectos.\nLe quedan " + restantes + " intento(s).",
                            "Error de autenticación",
                            JOptionPane.ERROR_MESSAGE
                    );
                    txtClave.setText("");
                    txtClave.requestFocusInWindow();
                } else {
                    JOptionPane.showMessageDialog(
                            ventana,
                            "Ha superado el límite de 3 intentos fallidos.\nEl acceso ha sido bloqueado por seguridad.",
                            "Acceso bloqueado",
                            JOptionPane.ERROR_MESSAGE
                    );
                    txtUsuario.setEnabled(false);
                    txtClave.setEnabled(false);
                    chkMostrarClave.setEnabled(false);
                    btnIngresar.setEnabled(false);
                    btnLimpiar.setEnabled(false);
                }
            }
        });

        // 9. Armar la ventana y hacerla visible
        panelPrincipal.add(panelTitulo, BorderLayout.NORTH);
        panelPrincipal.add(panelFormulario, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);
        ventana.add(panelPrincipal);

        ventana.setVisible(true);
    }
}