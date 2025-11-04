package ejercicio_6;

public class ClimateSensor extends AgriculturalDevice implements IMeasurable{
    private String parametroMedido;
    private double rangoMinimo;
    private double rangoMaximo;
    private double valorActual;

    ClimateSensor(String id, String nombre, double consumoElectrico, String fabricante, String ubicacion, String modelo,
                  String parametroMedido, double rangoMinimo, double rangoMaximo) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion, modelo);
        this.parametroMedido = parametroMedido;
        this.rangoMinimo = rangoMinimo;
        this.rangoMaximo = rangoMaximo;
        this.valorActual = rangoMinimo; // Inicializa con el valor mínimo
    }

    public String getParametroMedido() {
        return parametroMedido;
    }

    public double getRangoMinimo() {
        return rangoMinimo;
    }

    public double getRangoMaximo() {
        return rangoMaximo;
    }

    public double getValorActual() {
        return valorActual;
    }

    public void setValorActual(double valorActual) {
        if (valorActual < rangoMinimo || valorActual > rangoMaximo) {
            throw new IllegalArgumentException("El valor actual está fuera del rango permitido.");
        }
        this.valorActual = valorActual;
    }

    @Override
    public String obtenerMedicion() {
        return String.format("El valor actual de %s es %.2f", parametroMedido, valorActual);
    }

    @Override
    public String getTipoMedicion() {
        return this.parametroMedido;
    }

    @Override
    public String detallesDelDispositivo() {
        return String.format("Sensor Climático [ID: %s, Parámetro: %s, Rango: %.2f - %.2f, Valor Actual: %.2f]",
                id, parametroMedido, rangoMinimo, rangoMaximo, valorActual);
    }
}