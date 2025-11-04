package ejercicio_6;
import java.util.List;
import java.time.LocalDate;

public class IrrigationValve extends AgriculturalDevice implements IActionable, IRecordable {

    private double diametro;
    private double flujoMaximo;
    private boolean estado; // true for open, false for closed

    private List<String> historialEventos = new java.util.ArrayList<>();
    
    IrrigationValve(String id, String nombre, String fabricante, double consumoElectrico, String ubicacion, String modelo, double diametro, double flujoMaximo) {
        super(id,nombre, fabricante, consumoElectrico, ubicacion, modelo);
        this.diametro = diametro;
        this.flujoMaximo = flujoMaximo;
        this.estado = false; // Initially closed
    }

    public double getDiametro() {
        return diametro;
    }   

    public double getFlujoMaximo() {
        return flujoMaximo;
    }
    
    public boolean isAbierta() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    @Override
    public String ejecutarAccion(String accion) {
        if (accion.equalsIgnoreCase("abrir")) {
            setEstado(true);
            return "Válvula abierta";
        } else if (accion.equalsIgnoreCase("cerrar")) {
            setEstado(false);
            return "Válvula cerrada";
        }
        return "Acción no reconocida";
    }

    @Override
    public String registrarEvento(String evento) {
        String eventoRegistrado = String.format("Evento; %s; Fecha: %s", evento, LocalDate.now().toString());
        historialEventos.add(eventoRegistrado);

        return eventoRegistrado;
    }

    @Override
    public List<String> obtenerHistorial() {
        return historialEventos;
    }

    @Override
    public String detallesDelDispositivo() {
        return String.format("Válvula de Riego [ID: %s, Nombre: %s, Fabricante: %s, Consumo: %.2fW, Ubicación: %s, Modelo: %s, Diámetro: %.2fcm, Flujo Máximo: %.2fl/min, Estado: %s]", 
                id, nombre, fabricante, consumoElectrico, ubicacion, modelo, diametro, flujoMaximo, estado ? "Abierta" : "Cerrada");
    }

    @Override
    public List<String> getAccionesDisponibles() {
        return java.util.Arrays.asList("abrir", "cerrar");
    }
}
