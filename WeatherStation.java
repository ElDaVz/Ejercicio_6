package ejercicio_6;

public class WeatherStation extends AgriculturalDevice implements IMeasurable, IRecordable {

    private double temperatura;
    private double humedad;
    private double velocidadViento;
    private double precipitacion;

    public WeatherStation(String id, String nombre, String fabricante, double consumoElectrico, String ubicacion, String modelo) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion, modelo);
        this.temperatura = 0.0;
        this.humedad = 0.0;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }

    public void setHumedad(double humedad) {
        this.humedad = humedad;
    }

    public void setVelocidadViento(double velocidadViento) {
        this.velocidadViento = velocidadViento;
    }

    public void setPrecipitacion(double precipitacion) {
        this.precipitacion = precipitacion;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public double getHumedad() {
        return humedad;
    }

    public double getVelocidadViento() {
        return velocidadViento;
    }

    public double getPrecipitacion() {
        return precipitacion;
    }


    @Override
    public String obtenerMedicion() {
        return String.format("Temperatura: %.2f °C, Humedad: %.2f %%", temperatura, humedad);
    }

    @Override
    public String getTipoMedicion() {
        return "Estación Meteorológica";
    }
    
    public String registrarEvento(String evento) {
        switch (evento.toLowerCase()) {
            case "lluvia ligera":
                this.precipitacion += 2.0;
                return "Evento registrado: Lluvia ligera. Precipitación actual: " + this.precipitacion + " mm.";
            case "viento fuerte":
                this.velocidadViento += 15.0;
                return "Evento registrado: Viento fuerte. Velocidad del viento actual: " + this.velocidadViento + " km/h.";
            default:
                return "Evento no reconocido.";
        }
    }

    @Override
    public java.util.List<String> obtenerHistorial() {
        return java.util.Arrays.asList("lluvia ligera", "viento fuerte");
    }

    @Override
    public String detallesDelDispositivo() {
        return String.format("WeatherStation [ID: %s, Nombre: %s, Fabricante: %s, Consumo: %.2fW, Ubicación: %s, Modelo: %s, Temperatura: %.2f °C, Humedad: %.2f %%, Velocidad Viento: %.2f km/h, Precipitación: %.2f mm]",
                id, nombre, fabricante, consumoElectrico, ubicacion, modelo, temperatura, humedad, velocidadViento, precipitacion);
    }

    @Override
    public int compareTo(AgriculturalDevice otro) {
        return Double.compare(this.consumoElectrico, otro.getConsumoElectrico());
    }
    
}
