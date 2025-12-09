// ============================================
// ENTREGABLE 2: Tarjeta de Débito (Encapsulamiento)
// Representa la tarjeta física que usa el usuario
// Demuestra encapsulamiento: el PIN está protegido
// ============================================
class TarjetaDebito {
    private String numeroTarjeta;
    
    // PIN encapsulado: private para proteger este dato sensible
    // NO tiene getter público - solo puede validarse, no exponerse
    private String pin;
    
    // Referencia a la cuenta bancaria asociada a esta tarjeta
    private CuentaBancaria cuenta;
    
    // Constructor: inicializa todos los atributos de la tarjeta
    public TarjetaDebito(String numeroTarjeta, String pin, CuentaBancaria cuenta) {
        this.numeroTarjeta = numeroTarjeta;
        this.pin = pin;
        this.cuenta = cuenta;
    }
    
    // Método para validar el PIN sin exponerlo
    // Demuestra encapsulamiento: puedes usar el PIN sin verlo
    // Retorna true si el PIN ingresado coincide con el almacenado
    public boolean validarPin(String pinIngresado) {
        return this.pin.equals(pinIngresado);
    }
    
    // Getters públicos para atributos que sí se pueden exponer
    public String getNumeroTarjeta() {
        return numeroTarjeta;
    }
    
    public CuentaBancaria getCuenta() {
        return cuenta;
    }
}