package ejercicio_6;

import java.util.ArrayList;
import java.util.List;

public class MonitoringDrone extends AgriculturalDevice implements IRecordable, IMeasurable, IActionable {
    private String resolucionCamara;
    private String tipoSensor;
    private double alturaVuelo;

    private List<String> historialEventos;

    MonitoringDrone(String id, String nombre, String fabricante, double consumoElectrico, String ubicacion, String modelo,
                    String resolucionCamara, String tipoSensor, double alturaVuelo) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion, modelo);
        this.historialEventos = new ArrayList<>();
        this.resolucionCamara = resolucionCamara;
        this.tipoSensor = tipoSensor;
        this.alturaVuelo = alturaVuelo;
    }

    public String getResolucionCamara() {
        return resolucionCamara;
    }

    public String getTipoSensor() {
        return tipoSensor;
    }

    public double getAlturaVuelo() {
        return alturaVuelo;
    }  

    public void setAlturaVuelo(double alturaVuelo) {
        this.alturaVuelo = alturaVuelo;
    }

    public String obtenerMedicion() {
        var tipoSensor = getTipoSensor();
        var alturaVuelo = getAlturaVuelo();
        return String.format("Medición del sensor %s a una altura de %.2f metros.", tipoSensor, alturaVuelo);
    }

    public String getTipoMedicion() {
        return getTipoSensor();
    }

    @Override
    public String ejecutarAccion(String accion) {
        if (!accion.equals("")) {
            var eventoRegistrado = registrarEvento(accion);
            return String.format("Acción '%s' ejecutada por el dron %s. Evento registrado: %s", accion, getNombre(), eventoRegistrado);
        } else {
            return "Acción no válida.";
        }
    }

    @Override
    public List<String> getAccionesDisponibles() {
        return List.of("Tomar foto", "Grabar video", "Inspeccionar cultivo", "Regresar a base");
    }

    @Override
    public String registrarEvento(String evento) {
        historialEventos.add(evento);
        return String.format("Evento registrado por el dron %s: %s", getNombre(), evento);
    }
    
    @Override
    public List<String> obtenerHistorial() {
        return historialEventos;
    }

    @Override
    public String detallesDelDispositivo() {
        return String.format("%s, Cámara: %s, Sensor: %s, Altura de vuelo: %.2f metros", 
                             super.toString(), resolucionCamara, tipoSensor, alturaVuelo);
    }
}
