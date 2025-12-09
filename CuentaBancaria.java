// ============================================
// ENTREGABLE 1: Clase Abstracta Base
// Representa una cuenta bancaria genérica
// abstract: no se puede instanciar directamente, solo heredar
// ============================================
abstract class CuentaBancaria {
    private final String numeroCuenta;
    protected double saldo;
    private String titular;
    private final String fechaCreacion;
    
    // Constructor normal (genera nueva fecha)
    public CuentaBancaria(String numeroCuenta, double saldo, String titular) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.titular = titular;
        this.fechaCreacion = new java.util.Date().toString();
    }
    
    // Constructor con fecha existente (para cargar desde BD)
    public CuentaBancaria(String numeroCuenta, double saldo, String titular, String fechaCreacion) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.titular = titular;
        this.fechaCreacion = fechaCreacion;
    }
    
    public String getNumeroCuenta() {
        return numeroCuenta;
    }
    
    public double getSaldo() {
        return saldo;
    }
    
    public String getTitular() {
        return titular;
    }
    
    public String getFechaCreacion() {
        return fechaCreacion;
    }
    
    public String depositar(double monto) {
        if (monto <= 0) {
            return "Error: El monto debe ser positivo";
        }
        this.saldo += monto;
        return "Depósito exitoso. Nuevo saldo: $" + this.saldo;
    }
    
    public abstract boolean retirar(double monto);
}