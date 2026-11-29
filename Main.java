import java.util.ArrayList;
import java.util.List;

// 1. Interfaz del Observador
interface ObservadorInventario {
    void actualizarStock(String codigoProducto, String nombreProducto, int stockActual);
}

// 2. Interfaz del Sujeto
interface SujetoInventario {
    void registrarObservador(ObservadorInventario o);
    void desvincularObservador(ObservadorInventario o);
    void notificarObservadores();
}

// 3. Sujeto Concreto
class ProductoInventario implements SujetoInventario {
    private String codigoProducto;
    private String nombreProducto;
    private int stockActual;
    private List<ObservadorInventario> observadores;

    public ProductoInventario(String codigoProducto, String nombreProducto, int stockInicial) {
        this.codigoProducto = codigoProducto;
        this.nombreProducto = nombreProducto;
        this.stockActual = stockInicial;
        this.observadores = new ArrayList<>();
    }

    public String getCodigoProducto() {
        return codigoProducto;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public int getStockActual() {
        return stockActual;
    }

    @Override
    public void registrarObservador(ObservadorInventario o) {
        observadores.add(o);
        System.out.println("[SISTEMA] Modulo oyente suscrito a cambios de inventario: " + codigoProducto);
    }

    @Override
    public void desvincularObservador(ObservadorInventario o) {
        observadores.remove(o);
        System.out.println("[SISTEMA] Modulo oyente desvinculado de cambios de inventario: " + codigoProducto);
    }

    @Override
    public void notificarObservadores() {
        for (ObservadorInventario o : observadores) {
            o.actualizarStock(codigoProducto, nombreProducto, stockActual);
        }
    }

    // Refactorizacion: El producto solo modifica su stock y notifica
    public void actualizarStock(int nuevoStock) {
        this.stockActual = nuevoStock;
        System.out.println("\n[INVENTARIO] Stock modificado para '" + nombreProducto + "' (" + codigoProducto + "): " + stockActual + " unidades");
        notificarObservadores();
    }
}

// 4. Observadores Concretos (Modulos desacoplados)
class ServicioFacturacion implements ObservadorInventario {
    @Override
    public void actualizarStock(String codigoProducto, String nombreProducto, int stockActual) {
        System.out.println("[SERVICIO FACTURACION] Verificando disponibilidades de facturacion para " + codigoProducto + " | Stock: " + stockActual);
    }
}

class ModuloEstadisticas implements ObservadorInventario {
    @Override
    public void actualizarStock(String codigoProducto, String nombreProducto, int stockActual) {
        System.out.println("[MODULO ESTADISTICAS] Recalculando indices de rotacion de inventario para " + nombreProducto);
    }
}

class ModuloBitacoraInventario implements ObservadorInventario {
    @Override
    public void actualizarStock(String codigoProducto, String nombreProducto, int stockActual) {
        System.out.println("[BITACORA INVENTARIO] Registrando auditoria de cambio de stock -> " + codigoProducto + ": " + stockActual + " unidades.");
    }
}

// 5. Clase Principal Ejecutable
public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   REFACTORIZACION HACIA BUS DE EVENTOS - INVENTARIO");
        System.out.println("==================================================\n");

        ProductoInventario producto = new ProductoInventario("PROD-7701", "Teclado Mecanico RGB", 50);

        ObservadorInventario facturacion = new ServicioFacturacion();
        ObservadorInventario estadisticas = new ModuloEstadisticas();
        ObservadorInventario bitacora = new ModuloBitacoraInventario();

        System.out.println("--- Suscribiendo modulos desacoplados ---");
        producto.registrarObservador(facturacion);
        producto.registrarObservador(estadisticas);
        producto.registrarObservador(bitacora);

        // Modificacion de stock 1 (Venta de 15 unidades -> Stock 35)
        producto.actualizarStock(35);

        // Modificacion de stock 2 (Reabastecimiento -> Stock 100)
        producto.actualizarStock(100);

        // Desvincular modulo de estadisticas
        System.out.println("\n--- Desvinculando Modulo de Estadisticas ---");
        producto.desvincularObservador(estadisticas);

        // Modificacion de stock 3 (Venta de 20 unidades -> Stock 80)
        producto.actualizarStock(80);
    }
}