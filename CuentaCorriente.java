// ============================================
// ENTREGABLE 5: Cuenta Corriente (Herencia)
// Especialización que SÍ permite sobregiro (saldo negativo)
// pero con límite máximo de deuda (-200)
// ============================================
class CuentaCorriente extends CuentaBancaria {
    // Atributo adicional: dinero extra que se puede usar cuando no hay saldo
    private double cupoSobregiro;
    
    // Constructor normal (crea nueva fecha)
    public CuentaCorriente(String numeroCuenta, double saldo, String titular, double cupoSobregiro) {
        super(numeroCuenta, saldo, titular);
        this.cupoSobregiro = cupoSobregiro;
    }
    
    // Constructor con fecha existente (para cargar desde BD)
    public CuentaCorriente(String numeroCuenta, double saldo, String titular, double cupoSobregiro, String fechaCreacion) {
        super(numeroCuenta, saldo, titular, fechaCreacion);
        this.cupoSobregiro = cupoSobregiro;
    }
    
    @Override
    public boolean retirar(double monto) {
        if (monto <= 0) {
            System.out.println("Error: El monto debe ser positivo");
            return false;
        }
        
        double disponible = saldo + cupoSobregiro;
        
        if (disponible >= monto) {
            double nuevoSaldo = saldo - monto;
            
            if (nuevoSaldo < BancoConfig.LIMITE_DEUDA_MAXIMA) {
                System.out.println("Error: No puede deber más de $" + 
                                 Math.abs(BancoConfig.LIMITE_DEUDA_MAXIMA) + " al banco");
                System.out.println("Disponible para retirar: $" + 
                                 (saldo + cupoSobregiro + BancoConfig.LIMITE_DEUDA_MAXIMA));
                return false;
            }
            
            saldo = nuevoSaldo;
            
            if (saldo < 0) {
                saldo -= BancoConfig.COMISION_RETIRO;
                System.out.println("Retiro exitoso con sobregiro.");
                System.out.println("Comisión aplicada: $" + BancoConfig.COMISION_RETIRO);
            } else {
                System.out.println("Retiro exitoso.");
            }
            
            System.out.println("Nuevo saldo: $" + saldo);
            return true;
        } else {
            System.out.println("Fondos insuficientes. Disponible (incluyendo sobregiro): $" + disponible);
            return false;
        }
    }
    
    public double getCupoSobregiro() {
        return cupoSobregiro;
    }
}