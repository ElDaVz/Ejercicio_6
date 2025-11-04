package ejercicio_6;
import java.util.List;

public class IrrigationDrone extends AgriculturalDevice implements IActionable, IRecordable {
    private double capacidadTanque;
    private int autonomiaBateria;
    private double areaCobertura;
    private boolean enVuelo;

    private List<String> historialEventos = new java.util.ArrayList<>();

    IrrigationDrone(String id, String nombre, String fabricante, double consumoElectrico,
                    String ubicacion, String modelo, double capacidadTanque,
                    int autonomiaBateria, double areaCobertura) {

        super(id, nombre, fabricante, consumoElectrico, ubicacion, modelo);
        this.capacidadTanque = capacidadTanque;
        this.autonomiaBateria = autonomiaBateria;
        this.areaCobertura = areaCobertura;
        this.enVuelo = false;
    }

    public double getCapacidadTanque() {
        return capacidadTanque;
    }

    public int getAutonomiaBateria() {
        return autonomiaBateria;
    }

    public double getAreaCobertura() {
        return areaCobertura;
    }

    public boolean isEnVuelo() {
        return enVuelo;
    }

    @Override
    public String ejecutarAccion(String accion) {
        String resultado;
        switch (accion.toLowerCase()) {
            case "despegar":
                if (!enVuelo) {
                    enVuelo = true;
                    resultado = "El dron ha despegado.";
                } else {
                    resultado = "El dron ya está en vuelo.";
                }
                break;
            case "aterrizar":
                if (enVuelo) {
                    enVuelo = false;
                    resultado = "El dron ha aterrizado.";
                } else {
                    resultado = "El dron ya está en tierra.";
                }
                break;
            case "regar":
                if (enVuelo) {
                    resultado = "El dron está regando el área.";
                } else {
                    resultado = "El dron debe estar en vuelo para regar.";
                }
                break;
            default:
                resultado = "Acción no reconocida.";
        }
        registrarEvento("Acción ejecutada: " + accion + " - Resultado: " + resultado);
        return resultado;
    }

    @Override
    public List<String> getAccionesDisponibles() {
        return java.util.Arrays.asList("despegar", "aterrizar", "regar");
    }

    @Override
    public String registrarEvento(String evento) {
        historialEventos.add(evento);
        return "Evento registrado: " + evento;
    }

    @Override
    public List<String> obtenerHistorial() {
        return historialEventos;
    }

    @Override
    public String detallesDelDispositivo() {
        return String.format("%s [ID: %s, Consumo: %.2fW, Capacidad Tanque: %.2fL, Autonomía Batería: %dmin, Área Cobertura: %.2fm², En Vuelo: %b]",
                nombre, id, consumoElectrico, capacidadTanque, autonomiaBateria, areaCobertura, enVuelo);
    }
}
