// ============================================
// ENTREGABLE 3: Configuración Global (Static y Final)
// Clase que contiene todas las constantes del banco
// Palabras clave: static (pertenece a la clase), final (no puede cambiar)
// ============================================
class BancoConfig {
    // Constantes del banco (public static final = accesible desde cualquier lugar y no modificable)
    public static final double COMISION_RETIRO = 1.50;
    public static final double LIMITE_DIARIO = 500.00;
    public static final String NOMBRE_BANCO = "JavaGlobal Bank";
    public static final double LIMITE_DEUDA_MAXIMA = -200.00; // Límite máximo de deuda permitido
    
    // Credenciales del administrador (solo él puede agregar/eliminar cuentas)
    public static final String ADMIN_TARJETA = "9999999999999999";
    public static final String ADMIN_PIN = "0000";
    
    // Método estático: pertenece a la clase, no a objetos individuales
    // Puede llamarse sin crear una instancia: BancoConfig.obtenerHoraActual()
    public static String obtenerHoraActual() {
        return new java.util.Date().toString();
    }
}