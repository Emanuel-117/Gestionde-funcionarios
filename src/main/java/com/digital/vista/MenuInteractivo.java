/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template



package com.digital.vista;

import com.digital.conexion.DBManager;
import com.digital.controlador.FuncionarioControlador;
import com.digital.dao.DAOException;
import com.digital.modelo.Funcionario;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class MenuInteractivo{
    
    private final FuncionarioControlador controlador;
    private final Scanner scanner;
    private final SimpleDateFormat sdf;
    
    public MenuInteractivo() {
        this.controlador = new FuncionarioControlador();
        this.scanner = new Scanner(System.in);
        this.sdf = new SimpleDateFormat("dd/MM/yyyy");
    }
    
    public void iniciar() {
        if (!DBManager.probarConexion()) {
            System.out.println("ERROR: No se pudo conectar a la base de datos");
            return;
        }
        
        boolean continuar = true;
        
        while (continuar) {
            mostrarMenu();
            int opcion = leerOpcion();
            
            switch (opcion) {
                case 1 -> listarFuncionarios();
                case 2 -> buscarFuncionario();
                case 3 -> crearFuncionario();
                case 4 -> actualizarFuncionario();
                case 5 -> eliminarFuncionario();
                case 0 -> {
                    System.out.println("\n¡Hasta luego!");
                    continuar = false;
                }
                default -> System.out.println("\n❌ Opción inválida");
            }
        }
        
        scanner.close();
    }
    
    private void mostrarMenu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("     SISTEMA DE GESTIÓN DE FUNCIONARIOS - ANTIOQUIA");
        System.out.println("=".repeat(60));
        System.out.println("1. Listar todos los funcionarios");
        System.out.println("2. Buscar funcionario por ID");
        System.out.println("3. Crear nuevo funcionario");
        System.out.println("4. Actualizar funcionario");
        System.out.println("5. Eliminar funcionario");
        System.out.println("0. Salir");
        System.out.println("=".repeat(60));
        System.out.print("Seleccione una opción: ");
    }
    
    private int leerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    // ========== OPCIÓN 1: LISTAR ==========
    private void listarFuncionarios() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("LISTADO DE FUNCIONARIOS");
        System.out.println("=".repeat(60));
        
        try {
            List<Funcionario> funcionarios = controlador.obtenerTodos();
            
            if (funcionarios.isEmpty()) {
                System.out.println("No hay funcionarios registrados.");
                return;
            }
            
            System.out.println("Total: " + funcionarios.size() + " funcionarios\n");
            
            for (Funcionario f : funcionarios) {
                System.out.println("-".repeat(60));
                System.out.println("ID: " + f.getTipoIdentificacion() + " " + f.getNumeroIdentificacion());
                System.out.println("Nombre: " + f.getNombres() + " " + f.getApellidos());
                System.out.println("Teléfono: " + f.getTelefono());
                System.out.println("Dirección: " + f.getDireccion());
            }
            System.out.println("-".repeat(60));
            
        } catch (DAOException e) {
            System.out.println("❌ ERROR: " + e.getMessage());
        }
    }
    
    // ========== OPCIÓN 2: BUSCAR ==========
    private void buscarFuncionario() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("BUSCAR FUNCIONARIO");
        System.out.println("=".repeat(60));
        
        System.out.print("Tipo de identificación (CC/CE/PA/TI): ");
        String tipoId = scanner.nextLine().toUpperCase();
        
        System.out.print("Número de identificación: ");
        String numId = scanner.nextLine();
        
        try {
            Funcionario f = controlador.obtenerPorId(tipoId, numId);
            
            if (f == null) {
                System.out.println("\n❌ No se encontró funcionario con esa identificación");
                return;
            }
            
            System.out.println("\n✅ FUNCIONARIO ENCONTRADO:");
            System.out.println("-".repeat(60));
            System.out.println("ID: " + f.getTipoIdentificacion() + " " + f.getNumeroIdentificacion());
            System.out.println("Nombre: " + f.getNombres() + " " + f.getApellidos());
            System.out.println("Estado civil: " + f.getEstadoCivil());
            System.out.println("Sexo: " + f.getSexo());
            System.out.println("Teléfono: " + f.getTelefono());
            System.out.println("Dirección: " + f.getDireccion());
            if (f.getFechaNacimiento() != null) {
                System.out.println("Fecha nacimiento: " + sdf.format(f.getFechaNacimiento()));
            }
            System.out.println("-".repeat(60));
            
        } catch (DAOException e) {
            System.out.println("❌ ERROR: " + e.getMessage());
        }
    }
    
    // ========== OPCIÓN 3: CREAR ==========
    private void crearFuncionario() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("CREAR NUEVO FUNCIONARIO");
        System.out.println("=".repeat(60));
        
        Funcionario f = new Funcionario();
        
        System.out.print("Tipo de identificación (CC/CE/PA/TI): ");
        f.setTipoIdentificacion(scanner.nextLine().toUpperCase());
        
        System.out.print("Número de identificación: ");
        f.setNumeroIdentificacion(scanner.nextLine());
        
        System.out.print("Nombres: ");
        f.setNombres(scanner.nextLine());
        
        System.out.print("Apellidos: ");
        f.setApellidos(scanner.nextLine());
        
        System.out.print("Estado civil: ");
        f.setEstadoCivil(scanner.nextLine());
        
        System.out.print("Sexo (M/F): ");
        f.setSexo(scanner.nextLine().toUpperCase());
        
        System.out.print("Dirección: ");
        f.setDireccion(scanner.nextLine());
        
        System.out.print("Teléfono: ");
        f.setTelefono(scanner.nextLine());
        
        System.out.print("Fecha de nacimiento (dd/MM/yyyy): ");
        String fechaStr = scanner.nextLine();
        
        try {
            Date fecha = sdf.parse(fechaStr);
            f.setFechaNacimiento(fecha);
        } catch (ParseException e) {
            System.out.println("⚠️ Fecha inválida, usando fecha actual");
            f.setFechaNacimiento(new Date());
        }
        
        // Llamar al controlador con try-catch
        try {
            controlador.crear(f);
            System.out.println("\n✅ ÉXITO: Funcionario creado correctamente");
            
        } catch (IllegalArgumentException e) {
            System.out.println("\n❌ ERROR DE VALIDACIÓN: " + e.getMessage());
        } catch (DAOException e) {
            System.out.println("\n❌ ERROR DE BASE DE DATOS: " + e.getMessage());
        }
    }
    
    // ========== OPCIÓN 4: ACTUALIZAR ==========
    private void actualizarFuncionario() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ACTUALIZAR FUNCIONARIO");
        System.out.println("=".repeat(60));
        
        System.out.print("Tipo de identificación: ");
        String tipoId = scanner.nextLine().toUpperCase();
        
        System.out.print("Número de identificación: ");
        String numId = scanner.nextLine();
        
        try {
            Funcionario f = controlador.obtenerPorId(tipoId, numId);
            
            if (f == null) {
                System.out.println("\n❌ No se encontró funcionario");
                return;
            }
            
            System.out.println("\n📝 Funcionario: " + f.getNombres() + " " + f.getApellidos());
            System.out.println("Deje en blanco para mantener el valor actual.\n");
            
            System.out.print("Nuevos nombres [" + f.getNombres() + "]: ");
            String nuevosNombres = scanner.nextLine();
            if (!nuevosNombres.isEmpty()) {
                f.setNombres(nuevosNombres);
            }
            
            System.out.print("Nuevos apellidos [" + f.getApellidos() + "]: ");
            String nuevosApellidos = scanner.nextLine();
            if (!nuevosApellidos.isEmpty()) {
                f.setApellidos(nuevosApellidos);
            }
            
            System.out.print("Nuevo teléfono [" + f.getTelefono() + "]: ");
            String nuevoTelefono = scanner.nextLine();
            if (!nuevoTelefono.isEmpty()) {
                f.setTelefono(nuevoTelefono);
            }
            
            System.out.print("Nueva dirección [" + f.getDireccion() + "]: ");
            String nuevaDireccion = scanner.nextLine();
            if (!nuevaDireccion.isEmpty()) {
                f.setDireccion(nuevaDireccion);
            }
            
            controlador.actualizar(f);
            System.out.println("\n✅ ÉXITO: Funcionario actualizado correctamente");
            
        } catch (IllegalArgumentException e) {
            System.out.println("\n❌ ERROR DE VALIDACIÓN: " + e.getMessage());
        } catch (DAOException e) {
            System.out.println("\n❌ ERROR DE BASE DE DATOS: " + e.getMessage());
        }
    }
    
    // ========== OPCIÓN 5: ELIMINAR ==========
    private void eliminarFuncionario() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ELIMINAR FUNCIONARIO");
        System.out.println("=".repeat(60));
        
        System.out.print("Tipo de identificación: ");
        String tipoId = scanner.nextLine().toUpperCase();
        
        System.out.print("Número de identificación: ");
        String numId = scanner.nextLine();
        
        try {
            Funcionario f = controlador.obtenerPorId(tipoId, numId);
            
            if (f == null) {
                System.out.println("\n❌ No se encontró funcionario");
                return;
            }
            
            System.out.println("\n⚠️  Funcionario a eliminar: " + f.getNombres() + " " + f.getApellidos());
            System.out.print("¿Está seguro? (S/N): ");
            String confirmacion = scanner.nextLine().toUpperCase();
            
            if (!confirmacion.equals("S")) {
                System.out.println("\n❌ Operación cancelada");
                return;
            }
            
            controlador.eliminar(tipoId, numId);
            System.out.println("\n✅ ÉXITO: Funcionario eliminado correctamente");
            
        } catch (IllegalArgumentException e) {
            System.out.println("\n❌ ERROR: " + e.getMessage());
        } catch (DAOException e) {
            System.out.println("\n❌ ERROR DE BASE DE DATOS: " + e.getMessage());
        }
    }
    
    public static void main(String[] args) {
        MenuInteractivo menu = new MenuInteractivo();
        menu.iniciar();
    }
}
*/