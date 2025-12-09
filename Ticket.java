// ============================================
// ENTREGABLE 7: Ticket (Recibo de transacción)
// Genera comprobantes de cada operación realizada
// ============================================
class Ticket {
    // final: estos valores no pueden cambiar después de crearse el ticket
    private final String idTransaccion;
    private final double monto;
    private final String fecha;
    private final String tipoOperacion;
    private final String numeroCuenta;
    
    // Constructor: inicializa todos los datos del ticket
    public Ticket(String idTransaccion, double monto, String tipoOperacion, String numeroCuenta) {
        this.idTransaccion = idTransaccion;
        this.monto = monto;
        // Llama al método static de BancoConfig para obtener la hora
        this.fecha = BancoConfig.obtenerHoraActual();
        this.tipoOperacion = tipoOperacion;
        this.numeroCuenta = numeroCuenta;
    }
    
    // @Override: redefine el método toString() de la clase Object
    // Se llama automáticamente cuando imprimes el objeto: System.out.println(ticket)
    @Override
    public String toString() {
        // Retorna un String formateado como recibo
        return "\n" +
               "========================================\n" +
               "         " + BancoConfig.NOMBRE_BANCO + "\n" +
               "========================================\n" +
               "ID Transacción: " + idTransaccion + "\n" +
               "Tipo: " + tipoOperacion + "\n" +
               "Monto: $" + monto + "\n" +
               "Cuenta: " + numeroCuenta + "\n" +
               "Fecha: " + fecha + "\n" +
               "========================================\n";
    }
}