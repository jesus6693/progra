import model.Catalogo;
import model.Cliente;
import model.ServicioLimon;

public class App {
    public static void main(String[] args) throws Exception {
        
        // EJEMPLO 1: Orden básica con descuento por volumen (5 o más ítems)
        System.out.println("=== EJEMPLO 1: Orden básica con descuento por volumen ===\n");
        Cliente cliente1 = new Cliente("Juan Pérez", "3001234567");
        ServicioLimon servicio1 = new ServicioLimon(cliente1);
        
        Catalogo.mostrarCatalogo();
        
        System.out.println("\nAgregando ítems a la orden...");
        servicio1.agregarItem(1, 5); // 5 camisas (descuento por volumen)
        servicio1.agregarItem(2, 3); // 3 pantalones (precio normal)
        
        servicio1.confirmarOrden();
        System.out.println(servicio1.mostrarResumen());
        
        
        // EJEMPLO 2: Orden con servicio exprés (10% de recargo)
        System.out.println("\n\n=== EJEMPLO 2: Orden con servicio exprés ===\n");
        Cliente cliente2 = new Cliente("María García", "3009876543");
        ServicioLimon servicio2 = new ServicioLimon(cliente2);
        
        servicio2.agregarItem(1, 2); // 2 camisas
        servicio2.agregarItem(3, 1); // 1 chaqueta
        servicio2.setServicioExpres(true); // Activar servicio exprés
        
        servicio2.confirmarOrden();
        System.out.println(servicio2.mostrarResumen());
        
        
        // EJEMPLO 3: Orden con descuento del 5% (total > $60,000)
        System.out.println("\n\n=== EJEMPLO 3: Orden con descuento del 5% (total > $60,000) ===\n");
        Cliente cliente3 = new Cliente("Carlos Rodríguez", "3005551234");
        ServicioLimon servicio3 = new ServicioLimon(cliente3);
        
        servicio3.agregarItem(3, 8); // 8 chaquetas (descuento por volumen)
        servicio3.setServicioExpres(true); // Con servicio exprés
        
        servicio3.confirmarOrden();
        System.out.println(servicio3.mostrarResumen());
        
        
        // PRUEBA 1: Validar que no se aceptan cantidades <= 0
        System.out.println("\n\n=== PRUEBA 1: Validar cantidad <= 0 ===\n");
        try {
            Cliente clienteTest1 = new Cliente("Test Cliente", "3000000000");
            ServicioLimon servicioTest1 = new ServicioLimon(clienteTest1);
            servicioTest1.agregarItem(1, 0); // Cantidad inválida
            System.out.println("ERROR: Debería haber lanzado una excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Prueba exitosa: " + e.getMessage());
        }
        
        try {
            Cliente clienteTest2 = new Cliente("Test Cliente", "3000000000");
            ServicioLimon servicioTest2 = new ServicioLimon(clienteTest2);
            servicioTest2.agregarItem(1, -5); // Cantidad negativa
            System.out.println("ERROR: Debería haber lanzado una excepción");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Prueba exitosa: " + e.getMessage());
        }
        
        
        // PRUEBA 2: Validar que no se puede editar una orden confirmada
        System.out.println("\n\n=== PRUEBA 2: Validar que no se puede editar orden confirmada ===\n");
        try {
            Cliente clienteTest3 = new Cliente("Test Cliente", "3000000000");
            ServicioLimon servicioTest3 = new ServicioLimon(clienteTest3);
            servicioTest3.agregarItem(1, 2);
            servicioTest3.confirmarOrden();
            servicioTest3.agregarItem(2, 3); // Intentar agregar después de confirmar
            System.out.println("ERROR: Debería haber lanzado una excepción");
        } catch (IllegalStateException e) {
            System.out.println("✓ Prueba exitosa: " + e.getMessage());
        }
        
    }
}
