package BIBLIOTECA;

import java.util.Scanner;
import java.io.*;
import javax.swing.JOptionPane;

public class BIBLIOTECA {

    static Scanner leer = new Scanner(System.in);

    static String[] titulos = new String[100];
    static String[] autores = new String[100];
    static String[] isbns = new String[100];
    static int[] stock = new int[100];

    static int contador = 0;
    
    static String[] usuarios = new String[100];
    static String[] claves = new String[100];

    static int totalUsuarios = 0;
    
    public static void main(String[] args) {

        cargarLibrosTXT();

        menu();
        }

        // ==============================
        // MENÚ PRINCIPAL
        // ==============================

        public static void menu() {

            int opcion;

            do {

                String menu = """
                        
                        ==============================
                        BIBLIOTECA SOFTINC
                        ==============================
                        
                        1. Estudiante
                        2. Administrador
                        3. Registrar Estudiante
                        4. Salir

                        
                        Seleccione una opción:
                        """;

                opcion = Integer.parseInt(
                        JOptionPane.showInputDialog(menu));

            switch (opcion) {

                case 1:
                    loginUsuario();
                    break;

                case 2:
                    loginAdministrador();
                    break;

                case 3:
                    registrarEstudiante();
                    break;

                case 4:
                    JOptionPane.showMessageDialog(
                            null,
                            "Programa finalizado");
                    break;

                default:
                    JOptionPane.showMessageDialog(
                            null,
                            "Opción inválida");
            }

        } while (opcion != 4);
        }

    // LOGIN USUARIO
    public static void loginUsuario() {

        String usuario;
        String clave;

        boolean acceso = false;

        usuario = JOptionPane.showInputDialog("Usuario:");

        
        clave = JOptionPane.showInputDialog("Contraseña:");

        // VALIDAR USUARIOS REGISTRADOS
        for (int i = 0; i < totalUsuarios; i++) {

            if (usuarios[i].equals(usuario)
                    && claves[i].equals(clave)) {

                acceso = true;
            }
        }

        if (acceso) {

            menuUsuario();

        } else {

        	JOptionPane.showMessageDialog(null, "Credenciales incorrectas");
        }
    }

    // LOGIN ADMIN
    public static void loginAdministrador() {

        String usuario;
        String clave;

        usuario = JOptionPane.showInputDialog("Usuario administrador:");
        
        clave = JOptionPane.showInputDialog("Contraseña:");

        if (usuario.equals("admin") && clave.equals("admin123")) {

            menuAdministrador();

        } else {

        	JOptionPane.showMessageDialog(null, "Credenciales incorrectas");
        }
    }

    // MENU ADMINISTRADOR
    public static void menuAdministrador() {

        int opcion;

        do {

        	String menu = """
                    
                    ==============================
                    MENU ADMINISTRADOR
                    ==============================
                    
                    1. Ver inventario
                    2. Agregar libro
                    3. Eliminar libro
                    4. Reportes
                    5. Actualizar Libro
                    6. Salir

                    
                    Seleccione una opción:
                    """;

            opcion = Integer.parseInt(
                    JOptionPane.showInputDialog(menu));
            
            switch (opcion) {

                case 1:
                    verInventario();
                    break;

                case 2:
                    agregarLibro();
                    break;

                case 3:
                    eliminarLibro();
                    break;
                case 4:
                	generarReportes();
                    break;
                  
                case 5:
                	actualizarLibro();
                    break;

                case 6:
                    JOptionPane.showMessageDialog(
                            null,
                            "Programa finalizado");

                default:
                    JOptionPane.showMessageDialog(
                            null,
                            "Opción inválida");
            }

        } while (opcion != 6);
    }

	

	// MENU USUARIO
    public static void menuUsuario() {

        int opcion;

        do {
String menu = """
                    
                    ==============================
                    MENU USUARIO
                    ==============================
                    
                    1. Ver libros
                    2. Solicitar libros
                    3. Volver
                    
                    Seleccione una opción:
                    """;

            opcion = Integer.parseInt(
                    JOptionPane.showInputDialog(menu));

            switch (opcion) {

                case 1:
                    verInventario();
                    break;

                case 2:
                    solicitarLibro();
                    break;

                case 3:
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 3);
    }

    // AGREGAR LIBRO
    public static void agregarLibro() {
     
        String nuevoISBN = JOptionPane.showInputDialog("Ingrese ISBN:");

        for (int i = 0; i < contador; i++) {
            if (isbns[i].equalsIgnoreCase(nuevoISBN)) {
                JOptionPane.showMessageDialog(null, "ERROR: Ya existe un libro con ese ISBN");
                return;
            }
        }


        String nuevoTitulo = JOptionPane.showInputDialog(null, "Ingrese el Título:");
        String nuevoAutor = JOptionPane.showInputDialog(null, "Ingrese el Autor:");
        String entrada = JOptionPane.showInputDialog(null, "Ingrese la Cantidad (Stock):");

        try {
            int cantidad = Integer.parseInt(entrada);

            if (cantidad < 0) {
                JOptionPane.showMessageDialog(null, "ERROR: El stock no puede ser negativo", "Error de Validación", JOptionPane.ERROR_MESSAGE);
                return; 
            }
            isbns[contador] = nuevoISBN;
            titulos[contador] = nuevoTitulo;
            autores[contador] = nuevoAutor;
            stock[contador] = cantidad;

            contador++;
            guardarLibrosTXT();

            JOptionPane.showMessageDialog(null, "Libro agregado correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "ERROR: Debe ingresar un número válido", "Error de Formato", JOptionPane.ERROR_MESSAGE);
        }
    }
    // VER INVENTARIO
    public static void verInventario() {
        if (contador == 0) {
            JOptionPane.showMessageDialog(null, "No hay libros registrados");
            return;
        }

        StringBuilder lista = new StringBuilder("===== INVENTARIO =====\n");
        for (int i = 0; i < contador; i++) {
            lista.append("\nLibro #").append(i + 1)
                 .append("\nTítulo: ").append(titulos[i])
                 .append("\nAutor: ").append(autores[i])
                 .append("\nCantidad: ").append(stock[i])
                 .append("\nISBN: ").append(isbns[i])
                 .append("\n----------------------");
        }
        JOptionPane.showMessageDialog(null, lista.toString());
    }

    // ELIMINAR LIBRO
    public static void eliminarLibro() {
        String eliminar = JOptionPane.showInputDialog("Ingrese el título del libro a eliminar:");
        boolean encontrado = false;

        for (int i = 0; i < contador; i++) {
            if (titulos[i].equalsIgnoreCase(eliminar)) {
                for (int j = i; j < contador - 1; j++) {
                    titulos[j] = titulos[j + 1];
                    autores[j] = autores[j + 1];
                    stock[j] = stock[j + 1];
                    isbns[j] = isbns[j + 1];
                }
                contador--;
                encontrado = true;
                guardarLibrosTXT();
                JOptionPane.showMessageDialog(null, "Libro eliminado");
                break;
            }
        }
        if (!encontrado) JOptionPane.showMessageDialog(null, "Libro no encontrado");
    }


    // SOLICITAR LIBRO
    public static void solicitarLibro() {
        String solicitar = JOptionPane.showInputDialog("Ingrese el título del libro:");
        for (int i = 0; i < contador; i++) {
            if (titulos[i].equalsIgnoreCase(solicitar)) {
                if (stock[i] > 0) {
                    stock[i]--;
                    guardarLibrosTXT();
                    JOptionPane.showMessageDialog(null, "Solicitado. Stock restante: " + stock[i]);
                } else {
                    JOptionPane.showMessageDialog(null, "No hay stock disponible");
                }
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "Libro no encontrado");
    }
    
    // REPORTES (GRÁFICO)
    public static void generarReportes() {
        if (contador == 0) {
            JOptionPane.showMessageDialog(null, "No hay libros registrados");
            return;
        }

        int mayor = stock[0], menor = stock[0];
        String libroMayor = titulos[0], libroMenor = titulos[0];
        StringBuilder agotados = new StringBuilder();

        for (int i = 0; i < contador; i++) {
            if (stock[i] > mayor) { mayor = stock[i]; libroMayor = titulos[i]; }
            if (stock[i] < menor) { menor = stock[i]; libroMenor = titulos[i]; }
            if (stock[i] == 0) agotados.append("- ").append(titulos[i]).append("\n");
        }

        String reporte = "MAYOR STOCK: " + libroMayor + " (" + mayor + ")\n" +
                         "MENOR STOCK: " + libroMenor + " (" + menor + ")\n" +
                         "TOTAL LIBROS: " + contador + "\n\n" +
                         "AGOTADOS:\n" + (agotados.length() > 0 ? agotados : "Ninguno");
        
        JOptionPane.showMessageDialog(null, reporte);
    }

    // ACTUALIZAR LIBRO (GRÁFICO)
    public static void actualizarLibro() {
        String buscar = JOptionPane.showInputDialog("Ingrese ISBN del libro a actualizar:");
        for (int i = 0; i < contador; i++) {
            if (isbns[i].equalsIgnoreCase(buscar)) {
                titulos[i] = JOptionPane.showInputDialog("Nuevo título:", titulos[i]);
                autores[i] = JOptionPane.showInputDialog("Nuevo autor:", autores[i]);
                stock[i] = Integer.parseInt(JOptionPane.showInputDialog("Nuevo stock:", stock[i]));
                guardarLibrosTXT();
                JOptionPane.showMessageDialog(null, "Actualizado correctamente");
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "Libro no encontrado");
    }

    // REGISTRAR ESTUDIANTE (GRÁFICO)
    public static void registrarEstudiante() {
        usuarios[totalUsuarios] = JOptionPane.showInputDialog("Nuevo usuario:");
        claves[totalUsuarios] = JOptionPane.showInputDialog("Nueva contraseña:");
        totalUsuarios++;
        JOptionPane.showMessageDialog(null, "Estudiante registrado correctamente");
    }

    // MÉTODOS DE ARCHIVO (Se mantienen igual)
    public static void guardarLibrosTXT() {
        try (PrintWriter escribir = new PrintWriter("libros.txt")) {
            for (int i = 0; i < contador; i++) {
                escribir.println(isbns[i] + ";" + titulos[i] + ";" + autores[i] + ";" + stock[i]);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al guardar");
        }
    }

    public static void cargarLibrosTXT() {
        File archivo = new File("libros.txt");
        if (!archivo.exists()) return;
        try (Scanner lector = new Scanner(archivo)) {
            while (lector.hasNextLine()) {
                String[] partes = lector.nextLine().split(";");
                if (partes.length == 4) {
                    isbns[contador] = partes[0];
                    titulos[contador] = partes[1];
                    autores[contador] = partes[2];
                    stock[contador] = Integer.parseInt(partes[3]);
                    contador++;
                }
            }
        } catch (Exception e) {
            System.out.println("Error al cargar");
        }
    }
}