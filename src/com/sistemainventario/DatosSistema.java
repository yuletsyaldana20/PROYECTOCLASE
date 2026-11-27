package com.sistemaRegiUnic ;

public class DatosSistema {
    public static final int MAX_USUARIOS = 50;
    public static final int MAX_PRODUCTOS = 100;
    // Arreglos paralelos para guardar los usuarios
    public static String[] usuarios = new String[MAX_USUARIOS];
    public static String[] claves = new String[MAX_USUARIOS];
    public static String[] nombres = new String[MAX_USUARIOS];
    public static String[] roles = new String[MAX_USUARIOS];
    public static int totalUsuarios = 0;
    // Arreglos paralelos para guardar los productos (Práctica N.º 1)
    public static String[] codigosProductos = new String[MAX_PRODUCTOS];
    public static String[] nombresProductos = new String[MAX_PRODUCTOS];
    public static double[] preciosProductos = new double[MAX_PRODUCTOS];
    public static int[] cantidadesProductos = new int[MAX_PRODUCTOS];
    public static int totalProductos = 0;
    // Bandera para evitar cargar los datos iniciales dos veces
    private static boolean inicializado = false;

    // Carga los 3 usuarios de prueba y 3 productos iniciales
    public static void cargarDatosIniciales() {
        if (inicializado) {
            return;
        }
        // Usuarios iniciales (uno para cada rol)
        agregarUsuario("admin", "1234", "Carlos Mendoza", "ADMIN");
        agregarUsuario("operador", "1234", "Laura Gómez", "OPERADOR");
        agregarUsuario("consulta", "1234", "Andrés Pérez", "CONSULTA");
        agregarUsuario("auditor", "1234", "Rosa Mendez", "AUDITOR");

        // Productos iniciales de ejemplo
        agregarProducto("P-001", "Teclado inalámbrico", 85000.0, 15);
        agregarProducto("P-002", "Mouse óptico USB", 35000.0, 30);
        agregarProducto("P-003", "Monitor 24 pulgadas", 650000.0, 8);
        inicializado = true;
    }

    // Busca usuario y contraseña; devuelve la posición (0, 1, 2...) o -1 si falla
    public static int validarLogin(String usuarioIngresado, String claveIngresada) {
        for (int i = 0; i < totalUsuarios; i++) {
            boolean coincideUsuario = usuarios[i].equalsIgnoreCase(usuarioIngresado);
            boolean coincideClave = claves[i].equals(claveIngresada);
            if (coincideUsuario && coincideClave) {
                return i;
            }
        }
        return -1;
    }
    // Revisa si un nombre de usuario ya está registrado
    public static boolean existeUsuario(String usuarioBuscado) {
        for (int i = 0; i < totalUsuarios; i++) {
            if (usuarios[i].equalsIgnoreCase(usuarioBuscado)) {
                return true;
            }
        }
        return false;
    }
    // Agrega un nuevo usuario al final de los arreglos paralelos
    public static boolean agregarUsuario(String usuario, String clave, String nombre, String
            rol) {
        if (totalUsuarios >= MAX_USUARIOS) {
            return false;
        }
        if (existeUsuario(usuario)) {
            return false;
        }
        usuarios[totalUsuarios] = usuario;
        claves[totalUsuarios] = clave;
        nombres[totalUsuarios] = nombre;
        roles[totalUsuarios] = rol;
        totalUsuarios++;
        return true;
    }

    // Elimina un usuario por su posición y corre los demás hacia la izquierda
    public static boolean eliminarUsuario(int indice) {
        if (indice < 0 || indice >= totalUsuarios) {
            return false;
        }
        for (int i = indice; i < totalUsuarios - 1; i++) {
            usuarios[i] = usuarios[i + 1];
            claves[i] = claves[i + 1];
            nombres[i] = nombres[i + 1];
            roles[i] = roles[i + 1];
        }
        usuarios[totalUsuarios - 1] = null;
        claves[totalUsuarios - 1] = null;
        nombres[totalUsuarios - 1] = null;
        roles[totalUsuarios - 1] = null;
        totalUsuarios--;
        return true;
    }

    // Revisa si un código de producto ya existe
    public static boolean existeProducto(String codigoBuscado) {
        for (int i = 0; i < totalProductos; i++) {
            if (codigosProductos[i].equalsIgnoreCase(codigoBuscado)) {
                return true;
            }
        }
        return false;
    }

    // Agrega un nuevo producto a los arreglos de inventario
    public static boolean agregarProducto(String codigo, String nombre, double precio, int
            cantidad) {
        if (totalProductos >= MAX_PRODUCTOS) {
            return false;
        }
        if (existeProducto(codigo)) {
            return false;
        }
        codigosProductos[totalProductos] = codigo;
        nombresProductos[totalProductos] = nombre;
        preciosProductos[totalProductos] = precio;
        cantidadesProductos[totalProductos] = cantidad;
        totalProductos++;
        return true;
    }
}