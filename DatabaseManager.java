import java.sql.*;
import java.util.ArrayList;

// ============================================
// GESTOR DE BASE DE DATOS SQLite
// Maneja todas las operaciones con la base de datos
// ============================================
public class DatabaseManager {
    private static final String DB_URL = "jdbc:sqlite:banco.db";
    private Connection connection;
    
    // Constructor: establece la conexión y crea las tablas si no existen
    public DatabaseManager() {
        try {
            connection = DriverManager.getConnection(DB_URL);
            crearTablas();
            System.out.println("✓ Conexión a base de datos establecida");
        } catch (SQLException e) {
            System.err.println("❌ Error al conectar con la base de datos: " + e.getMessage());
        }
    }
    
    // ============================================
    // Crea las tablas si no existen
    // ============================================
    private void crearTablas() {
        String sqlCuentas = "CREATE TABLE IF NOT EXISTS cuentas (" +
            "numero_cuenta TEXT PRIMARY KEY, " +
            "saldo REAL NOT NULL, " +
            "titular TEXT NOT NULL, " +
            "tipo_cuenta TEXT NOT NULL, " +
            "fecha_creacion TEXT NOT NULL, " +
            "tasa_interes REAL, " +
            "cupo_sobregiro REAL)";
        
        String sqlTarjetas = "CREATE TABLE IF NOT EXISTS tarjetas (" +
            "numero_tarjeta TEXT PRIMARY KEY, " +
            "pin TEXT NOT NULL, " +
            "numero_cuenta TEXT NOT NULL, " +
            "FOREIGN KEY (numero_cuenta) REFERENCES cuentas(numero_cuenta))";
        
        String sqlTransacciones = "CREATE TABLE IF NOT EXISTS transacciones (" +
            "id_transaccion TEXT PRIMARY KEY, " +
            "numero_cuenta TEXT NOT NULL, " +
            "tipo_operacion TEXT NOT NULL, " +
            "monto REAL NOT NULL, " +
            "fecha TEXT NOT NULL, " +
            "FOREIGN KEY (numero_cuenta) REFERENCES cuentas(numero_cuenta))";
        
        try (Statement stmt = connection.createStatement()) {
            stmt.execute(sqlCuentas);
            stmt.execute(sqlTarjetas);
            stmt.execute(sqlTransacciones);
            System.out.println("✓ Tablas verificadas/creadas");
        } catch (SQLException e) {
            System.err.println("❌ Error al crear tablas: " + e.getMessage());
        }
    }
    
    // ============================================
    // Inserta una cuenta de ahorro en la BD
    // ============================================
    public void insertarCuentaAhorro(CuentaAhorro cuenta, String numeroTarjeta, String pin) {
        String sqlCuenta = "INSERT OR REPLACE INTO cuentas VALUES (?, ?, ?, ?, ?, ?, NULL)";
        String sqlTarjeta = "INSERT OR REPLACE INTO tarjetas VALUES (?, ?, ?)";
        
        try (PreparedStatement pstmtCuenta = connection.prepareStatement(sqlCuenta);
             PreparedStatement pstmtTarjeta = connection.prepareStatement(sqlTarjeta)) {
            
            // Insertar cuenta
            pstmtCuenta.setString(1, cuenta.getNumeroCuenta());
            pstmtCuenta.setDouble(2, cuenta.getSaldo());
            pstmtCuenta.setString(3, cuenta.getTitular());
            pstmtCuenta.setString(4, "AHORRO");
            pstmtCuenta.setString(5, cuenta.getFechaCreacion());
            pstmtCuenta.setDouble(6, cuenta.getTasaInteres());
            pstmtCuenta.executeUpdate();
            
            // Insertar tarjeta
            pstmtTarjeta.setString(1, numeroTarjeta);
            pstmtTarjeta.setString(2, pin);
            pstmtTarjeta.setString(3, cuenta.getNumeroCuenta());
            pstmtTarjeta.executeUpdate();
            
        } catch (SQLException e) {
            System.err.println("❌ Error al insertar cuenta de ahorro: " + e.getMessage());
        }
    }
    
    // ============================================
    // Inserta una cuenta corriente en la BD
    // ============================================
    public void insertarCuentaCorriente(CuentaCorriente cuenta, String numeroTarjeta, String pin) {
        String sqlCuenta = "INSERT OR REPLACE INTO cuentas VALUES (?, ?, ?, ?, ?, NULL, ?)";
        String sqlTarjeta = "INSERT OR REPLACE INTO tarjetas VALUES (?, ?, ?)";
        
        try (PreparedStatement pstmtCuenta = connection.prepareStatement(sqlCuenta);
             PreparedStatement pstmtTarjeta = connection.prepareStatement(sqlTarjeta)) {
            
            // Insertar cuenta
            pstmtCuenta.setString(1, cuenta.getNumeroCuenta());
            pstmtCuenta.setDouble(2, cuenta.getSaldo());
            pstmtCuenta.setString(3, cuenta.getTitular());
            pstmtCuenta.setString(4, "CORRIENTE");
            pstmtCuenta.setString(5, cuenta.getFechaCreacion());
            pstmtCuenta.setDouble(6, cuenta.getCupoSobregiro());
            pstmtCuenta.executeUpdate();
            
            // Insertar tarjeta
            pstmtTarjeta.setString(1, numeroTarjeta);
            pstmtTarjeta.setString(2, pin);
            pstmtTarjeta.setString(3, cuenta.getNumeroCuenta());
            pstmtTarjeta.executeUpdate();
            
        } catch (SQLException e) {
            System.err.println("❌ Error al insertar cuenta corriente: " + e.getMessage());
        }
    }
    
    // ============================================
    // Carga todas las tarjetas desde la BD
    // ============================================
    public ArrayList<TarjetaDebito> cargarTarjetas() {
        ArrayList<TarjetaDebito> tarjetas = new ArrayList<>();
        String sql = "SELECT t.numero_tarjeta, t.pin, c.* " +
                     "FROM tarjetas t " +
                     "JOIN cuentas c ON t.numero_cuenta = c.numero_cuenta";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                String numeroTarjeta = rs.getString("numero_tarjeta");
                String pin = rs.getString("pin");
                String numeroCuenta = rs.getString("numero_cuenta");
                double saldo = rs.getDouble("saldo");
                String titular = rs.getString("titular");
                String tipoCuenta = rs.getString("tipo_cuenta");
                String fechaCreacion = rs.getString("fecha_creacion");
                
                CuentaBancaria cuenta;
                
                if (tipoCuenta.equals("AHORRO")) {
                    double tasaInteres = rs.getDouble("tasa_interes");
                    cuenta = new CuentaAhorro(numeroCuenta, saldo, titular, tasaInteres, fechaCreacion);
                } else {
                    double cupoSobregiro = rs.getDouble("cupo_sobregiro");
                    cuenta = new CuentaCorriente(numeroCuenta, saldo, titular, cupoSobregiro, fechaCreacion);
                }
                
                TarjetaDebito tarjeta = new TarjetaDebito(numeroTarjeta, pin, cuenta);
                tarjetas.add(tarjeta);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Error al cargar tarjetas: " + e.getMessage());
        }
        
        return tarjetas;
    }
    
    // ============================================
    // Actualiza el saldo de una cuenta
    // ============================================
    public void actualizarSaldo(String numeroCuenta, double nuevoSaldo) {
        String sql = "UPDATE cuentas SET saldo = ? WHERE numero_cuenta = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setDouble(1, nuevoSaldo);
            pstmt.setString(2, numeroCuenta);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("❌ Error al actualizar saldo: " + e.getMessage());
        }
    }
    
    // ============================================
    // Registra una transacción
    // ============================================
    public void registrarTransaccion(String idTransaccion, String numeroCuenta, 
                                     String tipoOperacion, double monto, String fecha) {
        String sql = "INSERT INTO transacciones VALUES (?, ?, ?, ?, ?)";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, idTransaccion);
            pstmt.setString(2, numeroCuenta);
            pstmt.setString(3, tipoOperacion);
            pstmt.setDouble(4, monto);
            pstmt.setString(5, fecha);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("❌ Error al registrar transacción: " + e.getMessage());
        }
    }
    
    // ============================================
    // Elimina una cuenta y su tarjeta asociada
    // ============================================
    public void eliminarCuenta(String numeroTarjeta) {
        // Primero obtener el número de cuenta
        String sqlGetCuenta = "SELECT numero_cuenta FROM tarjetas WHERE numero_tarjeta = ?";
        String sqlDeleteTarjeta = "DELETE FROM tarjetas WHERE numero_tarjeta = ?";
        String sqlDeleteCuenta = "DELETE FROM cuentas WHERE numero_cuenta = ?";
        
        try (PreparedStatement pstmtGet = connection.prepareStatement(sqlGetCuenta)) {
            pstmtGet.setString(1, numeroTarjeta);
            ResultSet rs = pstmtGet.executeQuery();
            
            if (rs.next()) {
                String numeroCuenta = rs.getString("numero_cuenta");
                
                // Eliminar tarjeta
                try (PreparedStatement pstmtTarjeta = connection.prepareStatement(sqlDeleteTarjeta)) {
                    pstmtTarjeta.setString(1, numeroTarjeta);
                    pstmtTarjeta.executeUpdate();
                }
                
                // Eliminar cuenta
                try (PreparedStatement pstmtCuenta = connection.prepareStatement(sqlDeleteCuenta)) {
                    pstmtCuenta.setString(1, numeroCuenta);
                    pstmtCuenta.executeUpdate();
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al eliminar cuenta: " + e.getMessage());
        }
    }
    
    // ============================================
    // Verifica si la base de datos está vacía
    // ============================================
    public boolean estaVacia() {
        String sql = "SELECT COUNT(*) as total FROM cuentas";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            return rs.getInt("total") == 0;
        } catch (SQLException e) {
            return true;
        }
    }
    
    // ============================================
    // Cierra la conexión a la base de datos
    // ============================================
    public void cerrar() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("✓ Conexión a base de datos cerrada");
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al cerrar conexión: " + e.getMessage());
        }
    }
}