package ejercicio_6;
import java.util.List;
import java.util.Scanner;

public class ConsoleView {
    private Scanner sc;

    public ConsoleView() {
        this.sc = new Scanner(System.in);
    }

    // Muestra menú Y lee opción
    public int mostrarMenu() {
        System.out.println("\n======== MENÚ PRINCIPAL =========");
        System.out.println("1. Listar todos los dispositivos");
        System.out.println("2. Buscar dispositivo");
        System.out.println("3. Ordenar por consumo eléctrico");
        System.out.println("0. Salir");
        System.out.print("Elija una opción: ");
        
        try {
            return Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Solicita una opción numérica
    public int solicitarOpcion() {
        System.out.print("Elija una opción: ");
        try {
            return Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // VOID - no retorna nada
    public void mostrarListaDispositivos(List<AgriculturalDevice> dispositivos) {
        if (dispositivos.isEmpty()) {
            System.out.println("No hay dispositivos para mostrar.");
            return;
        }
        
        System.out.println("\n┌" + "─".repeat(98) + "┐");
        for (int i = 0; i < dispositivos.size(); i++) {
            System.out.printf("│ %2d. %-93s │\n", (i+1), dispositivos.get(i).toString());
        }
        System.out.println("└" + "─".repeat(98) + "┘");
        System.out.println("Total: " + dispositivos.size() + " dispositivo(s)");
    }

    public void mostrarDetallesDispositivo(AgriculturalDevice dispositivo) {
        System.out.println("\n╔" + "═".repeat(80) + "╗");
        System.out.println("║" + centrar("DETALLES DEL DISPOSITIVO", 80) + "║");
        System.out.println("╠" + "═".repeat(80) + "╣");
        System.out.println(dispositivo.detallesDelDispositivo());
        System.out.println("╚" + "═".repeat(80) + "╝");
    }

    public String solicitarId() {
        System.out.print("Ingrese el ID del dispositivo: ");
        String id = sc.nextLine().trim();

        if (id.isEmpty()) {
            System.out.println("⚠️  ID no puede estar vacío.");
            return solicitarId();
        }

        return id;
    }

    public String solicitarNombre() {
        System.out.print("Ingrese el nombre (o parte de el nombre): ");
        String nombre = sc.nextLine().trim();

        if (nombre.isEmpty()) {
            System.out.println("⚠️  Nombre no puede estar vacío.");
            return solicitarNombre();
        }

        return nombre;
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarError(String error) {
        System.out.println("❌ ERROR: " + error);
    }

    public void mostrarSeparador() {
        System.out.println("─".repeat(100));
    }

    public void cerrar() {
        System.out.println("\n✓ Gracias por usar el sistema. ¡Hasta pronto!");
        sc.close();
    }

    // Método auxiliar para centrar texto
    private String centrar(String texto, int ancho) {
        int padding = (ancho - texto.length()) / 2;
        return " ".repeat(Math.max(0, padding)) + texto + " ".repeat(Math.max(0, ancho - texto.length() - padding));
    }
}