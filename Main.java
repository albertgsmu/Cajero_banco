import java.util.ArrayList;
import java.util.Scanner;

// ============================================
// ENTREGABLE 9 y 10: Cajero Automático con BASE DE DATOS
// Clase principal que simula el cajero automático
// Ahora con persistencia de datos en SQLite
// ============================================
public class Main {
    private static ArrayList<TarjetaDebito> tarjetas;
    private static Scanner scanner;
    private static int contadorTransacciones = 1000;
    private static boolean esModoAdmin = false;
    private static DatabaseManager db; // Nueva: gestor de BD
    
    // ============================================
    // MÉTODO MAIN: Punto de entrada del programa
    // ============================================
    public static void main(String[] args) {
        scanner = new Scanner(System.in);
        db = new DatabaseManager(); // Inicializa la conexión a BD
        
        // Carga datos desde la BD o inicializa con datos por defecto
        if (db.estaVacia()) {
            System.out.println("⚠ Base de datos vacía. Inicializando con datos por defecto...");
            inicializarBaseDatos();
        } else {
            tarjetas = db.cargarTarjetas();
            System.out.println("✓ " + tarjetas.size() + " cuentas cargadas desde la base de datos");
        }
        
        // BUCLE PRINCIPAL INFINITO
        while (true) {
            System.out.println("\n========================================");
            System.out.println("   Bienvenido a " + BancoConfig.NOMBRE_BANCO);
            System.out.println("========================================\n");
            
            boolean autenticacionExitosa = false;
            TarjetaDebito tarjetaActual = null;
            
            while (!autenticacionExitosa) {
                esModoAdmin = false;
                tarjetaActual = autenticarUsuario();
                
                if (tarjetaActual != null || esModoAdmin) {
                    autenticacionExitosa = true;
                } else {
                    System.out.println("\n⚠ Autenticación fallida. Intente nuevamente...\n");
                    System.out.println("========================================\n");
                }
            }
            
            if (esModoAdmin) {
                menuAdmin();
            } else {
                menuPrincipal(tarjetaActual);
            }
            
            System.out.println("\n🔄 Regresando a la pantalla principal...\n");
        }
    }
    
    // ============================================
    // Inicializa la BD con 11 cuentas por defecto
    // ============================================
    private static void inicializarBaseDatos() {
        tarjetas = new ArrayList<>();
        
        // Usuario 1
        CuentaAhorro cuenta1 = new CuentaAhorro("1001", 1000.0, "Juan Pérez", 2.5);
        TarjetaDebito tarjeta1 = new TarjetaDebito("4111111111111111", "1234", cuenta1);
        tarjetas.add(tarjeta1);
        db.insertarCuentaAhorro(cuenta1, "4111111111111111", "1234");
        
        // Usuario 2
        CuentaCorriente cuenta2 = new CuentaCorriente("2001", 500.0, "María García", 200.0);
        TarjetaDebito tarjeta2 = new TarjetaDebito("4222222222222222", "5678", cuenta2);
        tarjetas.add(tarjeta2);
        db.insertarCuentaCorriente(cuenta2, "4222222222222222", "5678");
        
        // Usuario 3
        CuentaAhorro cuenta3 = new CuentaAhorro("1002", 2500.0, "Carlos López", 3.0);
        TarjetaDebito tarjeta3 = new TarjetaDebito("4333333333333333", "9999", cuenta3);
        tarjetas.add(tarjeta3);
        db.insertarCuentaAhorro(cuenta3, "4333333333333333", "9999");
        
        // Usuario 4
        CuentaCorriente cuenta4 = new CuentaCorriente("2002", 750.0, "Ana Martínez", 150.0);
        TarjetaDebito tarjeta4 = new TarjetaDebito("4444444444444444", "4321", cuenta4);
        tarjetas.add(tarjeta4);
        db.insertarCuentaCorriente(cuenta4, "4444444444444444", "4321");
        
        // Usuario 5
        CuentaAhorro cuenta5 = new CuentaAhorro("1003", 3200.0, "Luis Rodríguez", 2.8);
        TarjetaDebito tarjeta5 = new TarjetaDebito("4555555555555555", "5555", cuenta5);
        tarjetas.add(tarjeta5);
        db.insertarCuentaAhorro(cuenta5, "4555555555555555", "5555");
        
        // Usuario 6
        CuentaCorriente cuenta6 = new CuentaCorriente("2003", 1200.0, "Sofia Hernández", 300.0);
        TarjetaDebito tarjeta6 = new TarjetaDebito("4666666666666666", "6666", cuenta6);
        tarjetas.add(tarjeta6);
        db.insertarCuentaCorriente(cuenta6, "4666666666666666", "6666");
        
        // Usuario 7
        CuentaAhorro cuenta7 = new CuentaAhorro("1004", 890.0, "Pedro Ramírez", 2.3);
        TarjetaDebito tarjeta7 = new TarjetaDebito("4777777777777777", "7777", cuenta7);
        tarjetas.add(tarjeta7);
        db.insertarCuentaAhorro(cuenta7, "4777777777777777", "7777");
        
        // Usuario 8
        CuentaCorriente cuenta8 = new CuentaCorriente("2004", 450.0, "Laura Gómez", 180.0);
        TarjetaDebito tarjeta8 = new TarjetaDebito("4888888888888888", "8888", cuenta8);
        tarjetas.add(tarjeta8);
        db.insertarCuentaCorriente(cuenta8, "4888888888888888", "8888");
        
        // Usuario 9
        CuentaAhorro cuenta9 = new CuentaAhorro("1005", 5600.0, "Diego Torres", 3.5);
        TarjetaDebito tarjeta9 = new TarjetaDebito("4000000000000001", "1111", cuenta9);
        tarjetas.add(tarjeta9);
        db.insertarCuentaAhorro(cuenta9, "4000000000000001", "1111");
        
        // Usuario 10
        CuentaCorriente cuenta10 = new CuentaCorriente("2005", 920.0, "Valentina Cruz", 250.0);
        TarjetaDebito tarjeta10 = new TarjetaDebito("4000000000000002", "2222", cuenta10);
        tarjetas.add(tarjeta10);
        db.insertarCuentaCorriente(cuenta10, "4000000000000002", "2222");
        
        // Usuario 11
        CuentaAhorro cuenta11 = new CuentaAhorro("1006", 1450.0, "Roberto Silva", 2.6);
        TarjetaDebito tarjeta11 = new TarjetaDebito("4000000000000003", "3333", cuenta11);
        tarjetas.add(tarjeta11);
        db.insertarCuentaAhorro(cuenta11, "4000000000000003", "3333");
        
        System.out.println("✓ Sistema inicializado con " + tarjetas.size() + " cuentas en la BD");
    }
    
    // ============================================
    // Autentica al usuario
    // ============================================
    private static TarjetaDebito autenticarUsuario() {
        System.out.println("Por favor, inserte su tarjeta...\n");
        System.out.print("Ingrese número de tarjeta: ");
        String numeroTarjeta = scanner.nextLine();
        
        if (numeroTarjeta.equals(BancoConfig.ADMIN_TARJETA)) {
            System.out.print("Ingrese PIN de administrador: ");
            String pin = scanner.nextLine();
            
            if (pin.equals(BancoConfig.ADMIN_PIN)) {
                esModoAdmin = true;
                System.out.println("\n¡Bienvenido Administrador!");
                return null;
            } else {
                System.out.println("❌ PIN de administrador incorrecto.");
                return null;
            }
        }
        
        TarjetaDebito tarjeta = buscarTarjeta(numeroTarjeta);
        
        if (tarjeta == null) {
            System.out.println("❌ Tarjeta no encontrada.");
            return null;
        }
        
        System.out.print("Ingrese su PIN: ");
        String pin = scanner.nextLine();
        
        if (tarjeta.validarPin(pin)) {
            System.out.println("\n✓ ¡Autenticación exitosa!");
            System.out.println("Bienvenido, " + tarjeta.getCuenta().getTitular());
            return tarjeta;
        } else {
            System.out.println("❌ PIN incorrecto.");
            return null;
        }
    }
    
    private static TarjetaDebito buscarTarjeta(String numero) {
        for (TarjetaDebito t : tarjetas) {
            if (t.getNumeroTarjeta().equals(numero)) {
                return t;
            }
        }
        return null;
    }
    
    // ============================================
    // Menú principal
    // ============================================
    private static void menuPrincipal(TarjetaDebito tarjeta) {
        boolean salir = false;
        
        while (!salir) {
            System.out.println("\n========== MENÚ PRINCIPAL ==========");
            System.out.println("1. Ver Saldo");
            System.out.println("2. Retirar");
            System.out.println("3. Depositar");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            
            String opcion = scanner.nextLine();
            
            switch (opcion) {
                case "1":
                    verSaldo(tarjeta);
                    break;
                case "2":
                    realizarRetiro(tarjeta);
                    break;
                case "3":
                    realizarDeposito(tarjeta);
                    break;
                case "4":
                    salir = true;
                    System.out.println("\nGracias por usar " + BancoConfig.NOMBRE_BANCO);
                    System.out.println("¡Hasta pronto!");
                    break;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }
        }
    }
    
    // ============================================
    // Menú administrador
    // ============================================
    private static void menuAdmin() {
        boolean salir = false;
        
        while (!salir) {
            System.out.println("\n========== MENÚ ADMINISTRADOR ==========");
            System.out.println("1. Listar todas las cuentas");
            System.out.println("2. Agregar nueva cuenta");
            System.out.println("3. Eliminar cuenta");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            
            String opcion = scanner.nextLine();
            
            switch (opcion) {
                case "1":
                    listarCuentas();
                    break;
                case "2":
                    agregarCuenta();
                    break;
                case "3":
                    eliminarCuenta();
                    break;
                case "4":
                    salir = true;
                    System.out.println("\nSesión de administrador finalizada.");
                    break;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }
        }
    }
    
    private static void listarCuentas() {
        System.out.println("\n========== LISTA DE CUENTAS ==========");
        System.out.println("Total de cuentas: " + tarjetas.size());
        System.out.println("--------------------------------------");
        
        for (int i = 0; i < tarjetas.size(); i++) {
            TarjetaDebito t = tarjetas.get(i);
            CuentaBancaria c = t.getCuenta();
            
            String tipo = (c instanceof CuentaAhorro) ? "AHORRO" : "CORRIENTE";
            
            System.out.println((i + 1) + ". " + tipo);
            System.out.println("   Tarjeta: " + t.getNumeroTarjeta());
            System.out.println("   Cuenta: " + c.getNumeroCuenta());
            System.out.println("   Titular: " + c.getTitular());
            System.out.println("   Saldo: $" + c.getSaldo());
            System.out.println("   Fecha de creación: " + c.getFechaCreacion());
            System.out.println("--------------------------------------");
        }
    }
    
    private static void agregarCuenta() {
        System.out.println("\n========== AGREGAR NUEVA CUENTA ==========");
        
        System.out.print("Tipo de cuenta (1=Ahorro, 2=Corriente): ");
        String tipo = scanner.nextLine();
        
        System.out.print("Número de tarjeta (16 dígitos): ");
        String numTarjeta = scanner.nextLine();
        
        if (buscarTarjeta(numTarjeta) != null) {
            System.out.println("Error: Esa tarjeta ya existe.");
            return;
        }
        
        System.out.print("PIN (4 dígitos): ");
        String pin = scanner.nextLine();
        
        System.out.print("Número de cuenta: ");
        String numCuenta = scanner.nextLine();
        
        System.out.print("Nombre del titular: ");
        String titular = scanner.nextLine();
        
        System.out.print("Saldo inicial: $");
        double saldo = Double.parseDouble(scanner.nextLine());
        
        if (tipo.equals("1")) {
            System.out.print("Tasa de interés (%): ");
            double tasa = Double.parseDouble(scanner.nextLine());
            
            CuentaAhorro cuenta = new CuentaAhorro(numCuenta, saldo, titular, tasa);
            TarjetaDebito tarjeta = new TarjetaDebito(numTarjeta, pin, cuenta);
            tarjetas.add(tarjeta);
            db.insertarCuentaAhorro(cuenta, numTarjeta, pin); // Guarda en BD
            
            System.out.println("\n✓ Cuenta de Ahorro creada exitosamente en la BD!");
            System.out.println("Fecha de creación: " + cuenta.getFechaCreacion());
        } else if (tipo.equals("2")) {
            System.out.print("Cupo de sobregiro: $");
            double sobregiro = Double.parseDouble(scanner.nextLine());
            
            CuentaCorriente cuenta = new CuentaCorriente(numCuenta, saldo, titular, sobregiro);
            TarjetaDebito tarjeta = new TarjetaDebito(numTarjeta, pin, cuenta);
            tarjetas.add(tarjeta);
            db.insertarCuentaCorriente(cuenta, numTarjeta, pin); // Guarda en BD
            
            System.out.println("\n✓ Cuenta Corriente creada exitosamente en la BD!");
            System.out.println("Fecha de creación: " + cuenta.getFechaCreacion());
        } else {
            System.out.println("Tipo de cuenta inválido.");
        }
    }
    
    private static void eliminarCuenta() {
        System.out.println("\n========== ELIMINAR CUENTA ==========");
        System.out.print("Ingrese el número de tarjeta a eliminar: ");
        String numTarjeta = scanner.nextLine();
        
        TarjetaDebito tarjeta = buscarTarjeta(numTarjeta);
        
        if (tarjeta == null) {
            System.out.println("Error: Tarjeta no encontrada.");
            return;
        }
        
        System.out.println("Titular: " + tarjeta.getCuenta().getTitular());
        System.out.println("Fecha de creación: " + tarjeta.getCuenta().getFechaCreacion());
        System.out.print("¿Está seguro de eliminar esta cuenta? (S/N): ");
        String confirmacion = scanner.nextLine();
        
        if (confirmacion.equalsIgnoreCase("S")) {
            tarjetas.remove(tarjeta);
            db.eliminarCuenta(numTarjeta); // Elimina de la BD
            System.out.println("✓ Cuenta eliminada exitosamente de la BD.");
        } else {
            System.out.println("Operación cancelada.");
        }
    }
    
    private static void verSaldo(TarjetaDebito tarjeta) {
        CuentaBancaria cuenta = tarjeta.getCuenta();
        
        System.out.println("\n--- CONSULTA DE SALDO ---");
        System.out.println("Cuenta: " + cuenta.getNumeroCuenta());
        System.out.println("Titular: " + cuenta.getTitular());
        System.out.println("Saldo actual: $" + cuenta.getSaldo());
        System.out.println("Fecha de creación: " + cuenta.getFechaCreacion());
        
        if (cuenta instanceof CuentaCorriente) {
            CuentaCorriente cc = (CuentaCorriente) cuenta;
            System.out.println("Sobregiro disponible: $" + cc.getCupoSobregiro());
            System.out.println("Total disponible: $" + (cuenta.getSaldo() + cc.getCupoSobregiro()));
        }
    }
    
    private static void realizarRetiro(TarjetaDebito tarjeta) {
        System.out.println("\n--- RETIRO ---");
        System.out.println("Límite diario: $" + BancoConfig.LIMITE_DIARIO);
        System.out.print("Ingrese el monto a retirar: $");
        
        try {
            double monto = Double.parseDouble(scanner.nextLine());
            
            if (monto > BancoConfig.LIMITE_DIARIO) {
                System.out.println("Error: El monto excede el límite diario de $" + BancoConfig.LIMITE_DIARIO);
                return;
            }
            
            CuentaBancaria cuenta = tarjeta.getCuenta();
            boolean exitoso = cuenta.retirar(monto);
            
            if (exitoso) {
                db.actualizarSaldo(cuenta.getNumeroCuenta(), cuenta.getSaldo()); // Actualiza BD
                
                String idTrx = "TRX-" + (contadorTransacciones++);
                Ticket ticket = new Ticket(idTrx, monto, "RETIRO", cuenta.getNumeroCuenta());
                db.registrarTransaccion(idTrx, cuenta.getNumeroCuenta(), "RETIRO", monto, 
                                       BancoConfig.obtenerHoraActual()); // Registra en BD
                System.out.println(ticket);
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Monto inválido");
        }
    }
    
    private static void realizarDeposito(TarjetaDebito tarjeta) {
        System.out.println("\n--- DEPÓSITO ---");
        System.out.print("Ingrese el monto a depositar: $");
        
        try {
            double monto = Double.parseDouble(scanner.nextLine());
            CuentaBancaria cuenta = tarjeta.getCuenta();
            
            String resultado = cuenta.depositar(monto);
            System.out.println(resultado);
            
            if (!resultado.startsWith("Error")) {
                db.actualizarSaldo(cuenta.getNumeroCuenta(), cuenta.getSaldo()); // Actualiza BD
                
                String idTrx = "TRX-" + (contadorTransacciones++);
                Ticket ticket = new Ticket(idTrx, monto, "DEPÓSITO", cuenta.getNumeroCuenta());
                db.registrarTransaccion(idTrx, cuenta.getNumeroCuenta(), "DEPÓSITO", monto, 
                                       BancoConfig.obtenerHoraActual()); // Registra en BD
                System.out.println(ticket);
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Monto inválido");
        }
    }
}