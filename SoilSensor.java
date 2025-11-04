package ejercicio_6;

import java.util.List;

public class SoilSensor extends AgriculturalDevice implements IMeasurable, IRecordable {
    private double profundidad;
    private String tipoSensor;
    private double valorActual;

    private List<String> historialEventos = new java.util.ArrayList<>();

    SoilSensor(String id, String nombre, String fabricante, double consumoElectrico, String ubicacion, String modelo, double profundidad, String tipoSensor) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion, modelo);
        this.profundidad = profundidad;
        this.tipoSensor = tipoSensor;
        this.valorActual = 0.0;
    }

    public double getProfundidad() {
        return profundidad;
    }

    public String getTipoSensor() {
        return tipoSensor;
    }

    public double getValorActual() {
        return valorActual;
    }

    public void setValorActual(double valorActual) {
        this.valorActual = valorActual;
    }

    @Override
    public String obtenerMedicion() {
        return String.format("Valor Actual: %.2f", valorActual);
    }

    @Override
    public String getTipoMedicion() {
        return this.tipoSensor;
    }
    @Override
    public String registrarEvento(String evento) {
        if (evento == null || evento.isEmpty()) {
            return "Evento inválido.";
        }
        historialEventos.add(evento);
        return "Evento registrado: " + evento;
    }

    public List<String> obtenerHistorial() {
        return historialEventos;
    }

    @Override
    public String detallesDelDispositivo() {
        return String.format("SoilSensor [ID: %s, Nombre: %s, Fabricante: %s, Consumo: %.2fW, Ubicación: %s, Modelo: %s, Profundidad: %.2f cm, Tipo de Sensor: %s, Valor Actual: %.2f]", 
                id, nombre, fabricante, consumoElectrico, ubicacion, modelo, profundidad, tipoSensor, valorActual);
    }
    
}
