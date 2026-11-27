package com.sistemaRegiUnic;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PanelAdministrativo {
    public static void mostrarPanel(String usuarioActual, String nombreCompleto, String rol) {
        // 1. Ventana principal del Panel Administrativo
        JFrame ventana = new JFrame("Panel Administrativo - Sistema de Inventario");
        ventana.setSize(820, 540);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));

        // 2. ZONA NORTH: Barra superior con bienvenida, insignia de rol y cerrar sesión
        JPanel panelSuperior = new JPanel(new BorderLayout(10, 10));
        panelSuperior.setBackground(new Color(27, 54, 93));
        panelSuperior.setBorder(BorderFactory.createEmptyBorder(14, 20, 14, 20));

        JPanel panelBienvenida = new JPanel(new GridLayout(2, 1));
        panelBienvenida.setOpaque(false);
        JLabel lblSistema = new JLabel("SISTEMA DE INVENTARIO · PANEL ADMINISTRATIVO");
        lblSistema.setFont(new Font("Arial", Font.BOLD, 16));
        lblSistema.setForeground(Color.WHITE);

        JLabel lblUsuario = new JLabel("Bienvenido(a): " + nombreCompleto + " (" + usuarioActual + ")");
        lblUsuario.setFont(new Font("Arial", Font.PLAIN, 13));
        lblUsuario.setForeground(new Color(203, 213, 225));

        panelBienvenida.add(lblSistema);
        panelBienvenida.add(lblUsuario);

        JPanel panelAccionesTop = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 5));
        panelAccionesTop.setOpaque(false);
// Etiqueta de color diferente según el rol usando switch
        JLabel lblInsigniaRol = new JLabel(" ROL: " + rol + " ");
        lblInsigniaRol.setFont(new Font("Arial", Font.BOLD, 12));
        lblInsigniaRol.setForeground(Color.WHITE);
        lblInsigniaRol.setOpaque(true);
        lblInsigniaRol.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));

        switch (rol) {
            case "ADMIN":
                lblInsigniaRol.setBackground(new Color(220, 38, 38));
                break;
            case "OPERADOR":
                lblInsigniaRol.setBackground(new Color(15, 118, 110));
                break;
            case "AUDITOR":
                lblInsigniaRol.setBackground(new Color(102, 0, 153)); // Morado pedido en el reto
                break;
            default:
                lblInsigniaRol.setBackground(new Color(37, 99, 235));
                break;
        }

        JButton btnCerrarSesion = new JButton("Cerrar sesión");
        btnCerrarSesion.setFont(new Font("Arial", Font.BOLD, 12));

        panelAccionesTop.add(lblInsigniaRol);
        panelAccionesTop.add(btnCerrarSesion);

        panelSuperior.add(panelBienvenida, BorderLayout.WEST);
        panelSuperior.add(panelAccionesTop, BorderLayout.EAST);

        // 3. ZONA CENTER: Contenedor de pestañas (JTabbedPane)
        JTabbedPane pestanas = new JTabbedPane();
        pestanas.setFont(new Font("Arial", Font.BOLD, 13));

        JLabel lblConteoProductos = new JLabel();
        JLabel lblConteoUsuarios = new JLabel();

        // --- PESTAÑA 1: INICIO (visible para TODOS los roles)---
        JPanel panelInicio = new JPanel(new BorderLayout(15, 15));
        panelInicio.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JPanel panelTarjetas = new JPanel(new GridLayout(1, 2, 15, 15));
        lblConteoProductos.setFont(new Font("Arial", Font.BOLD, 16));
        lblConteoProductos.setHorizontalAlignment(SwingConstants.CENTER);
        lblConteoProductos.setBorder(BorderFactory.createTitledBorder("Total de Productos"));

        lblConteoUsuarios.setFont(new Font("Arial", Font.BOLD, 16));
        lblConteoUsuarios.setHorizontalAlignment(SwingConstants.CENTER);
        lblConteoUsuarios.setBorder(BorderFactory.createTitledBorder("Total de Usuarios"));

        panelTarjetas.add(lblConteoProductos);
        panelTarjetas.add(lblConteoUsuarios);

        String permisosTexto;
        if (rol.equals("ADMIN")) {
            permisosTexto = "Permisos de ADMINISTRADOR:\n"
                    + "• Consultar el resumen e inventario completo.\n"
                    + "• Registrar nuevos productos en el inventario.\n"
                    + "• Crear y eliminar usuarios del sistema y asignar roles.";
        } else if (rol.equals("OPERADOR")) {
            permisosTexto = "Permisos de OPERADOR:\n"
                    + "• Consultar el resumen e inventario completo.\n"
                    + "• Registrar nuevos productos en el inventario.\n"
                    + "• (Restringido) No tiene acceso a la gestión de usuarios.";
        } else if (rol.equals("AUDITOR")) {
            permisosTexto = "Permisos de AUDITOR:\n"
                    + "• Consultar el resumen y la auditoría del inventario completo.\n"
                    + "• (Restringido) No puede registrar productos ni modificar usuarios.";
        } else {
            permisosTexto = "Permisos de CONSULTA (Solo lectura):\n"
                    + "• Consultar el resumen e inventario completo.\n"
                    + "• (Restringido) No puede registrar productos ni gestionar usuarios.";
        }

        JTextArea txtPermisos = new JTextArea(permisosTexto);
        txtPermisos.setEditable(false);
        txtPermisos.setFont(new Font("Arial", Font.PLAIN, 14));
        txtPermisos.setBackground(new Color(248, 250, 252));
        txtPermisos.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Sus permisos activos según el rol"),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));

        panelInicio.add(panelTarjetas, BorderLayout.NORTH);
        panelInicio.add(txtPermisos, BorderLayout.CENTER);

        // --- PESTAÑA 2: INVENTARIO (visible para TODOS los roles)---
        JPanel panelInventario = new JPanel(new BorderLayout(10, 10));
        panelInventario.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel panelNorteInv = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        JTextField txtBuscar = new JTextField(15);
        JButton btnBuscar = new JButton("Buscar");
        panelNorteInv.add(new JLabel("Buscar Producto:"));
        panelNorteInv.add(txtBuscar);
        panelNorteInv.add(btnBuscar);

        panelInventario.add(panelNorteInv, BorderLayout.NORTH);


        String[] columnasProductos = {"Código", "Nombre del Producto", "Precio ($)", "Cantidad"};
        DefaultTableModel modeloProductos = new DefaultTableModel(columnasProductos, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable tablaProductos = new JTable(modeloProductos);
        tablaProductos.setRowHeight(24);
        JScrollPane scrollProductos = new JScrollPane(tablaProductos);

// Función auxiliar (Runnable) para recargar la tabla de productos y contadores
        Runnable actualizarDatosVista = () -> {
            modeloProductos.setRowCount(0);
            for (int i = 0; i < DatosSistema.totalProductos; i++) {
                modeloProductos.addRow(new Object[]{
                        DatosSistema.codigosProductos[i],
                        DatosSistema.nombresProductos[i],
                        DatosSistema.preciosProductos[i],
                        DatosSistema.cantidadesProductos[i]
                });
            }
            lblConteoProductos.setText(DatosSistema.totalProductos + " registrados");
            lblConteoUsuarios.setText(DatosSistema.totalUsuarios + " activos");
        };


        btnBuscar.addActionListener(e -> {
            String textoBuscado = txtBuscar.getText().trim();
            modeloProductos.setRowCount(0);
            for (int i = 0; i < DatosSistema.totalProductos; i++) {
                if (DatosSistema.nombresProductos[i].toLowerCase().contains(textoBuscado.toLowerCase())) {
                    modeloProductos.addRow(new Object[]{
                            DatosSistema.codigosProductos[i],
                            DatosSistema.nombresProductos[i],
                            DatosSistema.preciosProductos[i],
                            DatosSistema.cantidadesProductos[i]
                    });
                }
            }
        });


        JButton btnActualizarInv = new JButton("Mostrar todo");
        btnActualizarInv.addActionListener(e -> {
            txtBuscar.setText("");
            actualizarDatosVista.run();
        });

        JPanel panelSurInv = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelSurInv.add(btnActualizarInv);

        panelInventario.add(scrollProductos, BorderLayout.CENTER);
        panelInventario.add(panelSurInv, BorderLayout.SOUTH);


        pestanas.addTab("Inicio", panelInicio);
        pestanas.addTab("Inventario", panelInventario);

        // --- PESTAÑA 3: REGISTRAR PRODUCTO (solo ADMIN y OPERADOR) ---
        if (rol.equals("ADMIN") || rol.equals("OPERADOR")) {
            JPanel panelRegistro = new JPanel(new BorderLayout(10, 15));
            panelRegistro.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

            JLabel lblTitReg = new JLabel("REGISTRO DE NUEVO PRODUCTO", SwingConstants.CENTER);
            lblTitReg.setFont(new Font("Arial", Font.BOLD, 17));

            JPanel formProd = new JPanel(new GridLayout(4, 2, 10, 12));
            JTextField txtCodigo = new JTextField();
            JTextField txtNombreProd = new JTextField();
            JTextField txtPrecio = new JTextField();
            JTextField txtCantidad = new JTextField();

            formProd.add(new JLabel("Código del producto:"));
            formProd.add(txtCodigo);
            formProd.add(new JLabel("Nombre del producto:"));
            formProd.add(txtNombreProd);
            formProd.add(new JLabel("Precio unitario:"));
            formProd.add(txtPrecio);
            formProd.add(new JLabel("Cantidad disponible:"));
            formProd.add(txtCantidad);

            JPanel botonesProd = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            JButton btnGuardarProd = new JButton("Guardar producto");
            botonesProd.add(btnGuardarProd);

            btnGuardarProd.addActionListener(e -> {
                String cod = txtCodigo.getText().trim();
                String nom = txtNombreProd.getText().trim();
                String strPrecio = txtPrecio.getText().trim();
                String strCant = txtCantidad.getText().trim();

                if (cod.isEmpty() || nom.isEmpty() || strPrecio.isEmpty() || strCant.isEmpty()) {
                    JOptionPane.showMessageDialog(ventana, "Todos los campos son obligatorios.", "Validación", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                double precio;
                try {
                    precio = Double.parseDouble(strPrecio);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(ventana, "El precio debe ser numérico (ej: 15000.50).", "Validación", JOptionPane.WARNING_MESSAGE);
                    txtPrecio.requestFocusInWindow();
                    return;
                }

                int cantidad;
                try {
                    cantidad = Integer.parseInt(strCant);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(ventana, "La cantidad debe ser un número entero (ej: 10).", "Validación", JOptionPane.WARNING_MESSAGE);
                    txtCantidad.requestFocusInWindow();
                    return;
                }

                boolean guardado = DatosSistema.agregarProducto(cod, nom, precio, cantidad);
                if (guardado) {
                    JOptionPane.showMessageDialog(ventana, "Producto guardado correctamente en el inventario.", "Registro exitoso", JOptionPane.INFORMATION_MESSAGE);
                    txtCodigo.setText("");
                    txtNombreProd.setText("");
                    txtPrecio.setText("");
                    txtCantidad.setText("");
                    actualizarDatosVista.run();
                } else {
                    JOptionPane.showMessageDialog(ventana, "No se pudo guardar: el código ya existe o el cupo está lleno.", "Error al registrar", JOptionPane.ERROR_MESSAGE);
                }
            });

            panelRegistro.add(lblTitReg, BorderLayout.NORTH);
            panelRegistro.add(formProd, BorderLayout.CENTER);
            panelRegistro.add(botonesProd, BorderLayout.SOUTH);

            pestanas.addTab("Registrar Producto", panelRegistro);
        }

        // --- PESTAÑA 4: GESTIÓN DE USUARIOS (SOLO PARA ADMIN) ---
        {
            JPanel panelUsuarios = new JPanel(new BorderLayout(10, 12));
            panelUsuarios.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

            JPanel formUser = new JPanel(new GridLayout(2, 4, 8, 8));
            formUser.setBorder(BorderFactory.createTitledBorder("Crear nuevo usuario"));

            JTextField txtNuevoUser = new JTextField();
            JPasswordField txtNuevaClave = new JPasswordField();
            JTextField txtNuevoNombre = new JTextField();
            String[] listaRoles = {"ADMIN", "OPERADOR", "CONSULTA", "AUDITOR"};
            JComboBox<String> cmbRol = new JComboBox<>(listaRoles);

            formUser.add(new JLabel("Usuario:"));
            formUser.add(txtNuevoUser);
            formUser.add(new JLabel("Contraseña:"));
            formUser.add(txtNuevaClave);
            formUser.add(new JLabel("Nombre completo:"));
            formUser.add(txtNuevoNombre);
            formUser.add(new JLabel("Rol:"));
            formUser.add(cmbRol);

            JButton btnCrearUsuario = new JButton("Crear usuario");
            JPanel panelTopUser = new JPanel(new BorderLayout(8, 0));
            panelTopUser.add(formUser, BorderLayout.CENTER);
            panelTopUser.add(btnCrearUsuario, BorderLayout.EAST);
// Tabla central de usuarios (sin mostrar contraseñas por seguridad)
            String[] columnasUsuarios = {"Usuario", "Nombre Completo", "Rol"};
            DefaultTableModel modeloUsuarios = new DefaultTableModel(columnasUsuarios, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

            JTable tablaUsuarios = new JTable(modeloUsuarios);
            tablaUsuarios.setRowHeight(24);
            JScrollPane scrollUsuarios = new JScrollPane(tablaUsuarios);

            Runnable recargarTablaUsuarios = () -> {
                modeloUsuarios.setRowCount(0);
                for (int i = 0; i < DatosSistema.totalUsuarios; i++) {
                    modeloUsuarios.addRow(new Object[]{
                            DatosSistema.usuarios[i],
                            DatosSistema.nombres[i],
                            DatosSistema.roles[i]
                    });
                }
                actualizarDatosVista.run();
            };

            // Evento: Crear usuario (CON EL RETO 1 INTEGRADO)
            btnCrearUsuario.addActionListener(e -> {
                String u = txtNuevoUser.getText().trim();
                String c = new String(txtNuevaClave.getPassword()).trim();
                String n = txtNuevoNombre.getText().trim();
                String r = (String) cmbRol.getSelectedItem();

                if (u.isEmpty() || c.isEmpty() || n.isEmpty()) {
                    JOptionPane.showMessageDialog(ventana, "Complete usuario, contraseña y nombre.", "Validación", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                if (c.length() < 4) {
                    JOptionPane.showMessageDialog(
                            ventana,
                            "La contraseña debe tener al menos 4 caracteres.",
                            "Contraseña muy corta",
                            JOptionPane.WARNING_MESSAGE
                    );
                    txtNuevaClave.requestFocusInWindow();
                    return;
                }

                boolean creado = DatosSistema.agregarUsuario(u, c, n, r);
                if (creado) {
                    JOptionPane.showMessageDialog(ventana, "Usuario '" + u + "' creado con rol " + r + ".", "Usuario creado", JOptionPane.INFORMATION_MESSAGE);
                    txtNuevoUser.setText("");
                    txtNuevaClave.setText("");
                    txtNuevoNombre.setText("");
                    recargarTablaUsuarios.run();
                } else {
                    JOptionPane.showMessageDialog(ventana, "Ese nombre de usuario ya existe o se alcanzó el límite.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

            JButton btnEliminarUsuario = new JButton("Eliminar usuario seleccionado");
            btnEliminarUsuario.addActionListener(e -> {
                int fila = tablaUsuarios.getSelectedRow();
                if (fila == -1) {
                    JOptionPane.showMessageDialog(ventana, "Seleccione primero un usuario de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                String userElegido = DatosSistema.usuarios[fila];
                if (userElegido.equalsIgnoreCase(usuarioActual)) {
                    JOptionPane.showMessageDialog(ventana, "No puede eliminar su propia cuenta mientras está en sesión.", "Acción no permitida", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int respuesta = JOptionPane.showConfirmDialog(
                        ventana,
                        "¿Está seguro de eliminar al usuario '" + userElegido + "'?",
                        "Confirmar eliminación",
                        JOptionPane.YES_NO_OPTION
                );

                if (respuesta == JOptionPane.YES_OPTION) {
                    DatosSistema.eliminarUsuario(fila);
                    recargarTablaUsuarios.run();
                }
            });

            JPanel panelSurUser = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            panelSurUser.add(btnEliminarUsuario);

            panelUsuarios.add(panelTopUser, BorderLayout.NORTH);
            panelUsuarios.add(scrollUsuarios, BorderLayout.CENTER);
            panelUsuarios.add(panelSurUser, BorderLayout.SOUTH);

            recargarTablaUsuarios.run();
            pestanas.addTab("Gestión de Usuarios", panelUsuarios);
            if (!rol.equals("ADMIN")) {
                pestanas.setEnabledAt(pestanas.getTabCount() - 1, false);

            }
// Cargar por primera vez los datos en la tabla y contadores
            actualizarDatosVista.run();

            // 4. ZONA SOUTH: Barra de estado inferior
            JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.LEFT));
            panelInferior.setBorder(BorderFactory.createEmptyBorder(4, 15, 6, 15));
            JLabel lblEstado = new JLabel("FESC Cúcuta · Programación Estructurada · Sesión activa como: " + rol);
            lblEstado.setFont(new Font("Arial", Font.PLAIN, 11));
            panelInferior.add(lblEstado);

            // 5. Evento del botón Cerrar sesión
            btnCerrarSesion.addActionListener(e -> {
                int confirmar = JOptionPane.showConfirmDialog(
                        ventana,
                        "¿Desea cerrar la sesión actual y volver al inicio de sesión?",
                        "Cerrar sesión",
                        JOptionPane.YES_NO_OPTION
                );
                if (confirmar == JOptionPane.YES_OPTION) {
                    ventana.dispose();
                    VentanaLogin.mostrarVentanaLogin();
                }
            });

            // 6. Ensamblar y mostrar la ventana
            panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
            panelPrincipal.add(pestanas, BorderLayout.CENTER);
            panelPrincipal.add(panelInferior, BorderLayout.SOUTH);

            ventana.add(panelPrincipal);
            ventana.setVisible(true);
        }
    }
}