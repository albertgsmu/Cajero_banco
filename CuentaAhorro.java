// ============================================
// ENTREGABLE 4: Cuenta de Ahorro (Herencia)
// extends: hereda todos los atributos y métodos de CuentaBancaria
// Especialización que NO permite sobregiro
// ============================================
class CuentaAhorro extends CuentaBancaria {
    // Atributo adicional específico de cuentas de ahorro
    private double tasaInteres;
    
    // Constructor normal (crea nueva fecha)
    public CuentaAhorro(String numeroCuenta, double saldo, String titular, double tasaInteres) {
        super(numeroCuenta, saldo, titular);
        this.tasaInteres = tasaInteres;
    }
    
    // Constructor con fecha existente (para cargar desde BD)
    public CuentaAhorro(String numeroCuenta, double saldo, String titular, double tasaInteres, String fechaCreacion) {
        super(numeroCuenta, saldo, titular, fechaCreacion);
        this.tasaInteres = tasaInteres;
    }
    
    @Override
    public boolean retirar(double monto) {
        if (monto <= 0) {
            System.out.println("Error: El monto debe ser positivo");
            return false;
        }
        
        if (saldo >= monto) {
            saldo -= monto;
            System.out.println("Retiro exitoso. Nuevo saldo: $" + saldo);
            return true;
        } else {
            System.out.println("Fondos insuficientes. Saldo actual: $" + saldo);
            return false;
        }
    }
    
    public double getTasaInteres() {
        return tasaInteres;
    }
}