package ejercicio_6;
import java.lang.Comparable;

abstract class AgriculturalDevice implements Comparable<AgriculturalDevice> {
    protected String id;
    protected String nombre;
    protected String fabricante;
    protected double consumoElectrico;
    protected String ubicacion;
    protected String modelo;

    AgriculturalDevice(String id, String nombre, String fabricante, double consumoElectrico, String ubicacion, String modelo) {
        this.id = id;
        this.nombre = nombre;
        this.fabricante = fabricante;
        this.consumoElectrico = consumoElectrico;
        this.ubicacion = ubicacion;
        this.modelo = modelo;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getFabricante() {
        return fabricante;
    }

    public double getConsumoElectrico() {
        return consumoElectrico;
    }

    public String getUbicacion() {
        return ubicacion;
    }   

    public String getModelo() {
        return modelo;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    @Override
    public int compareTo(AgriculturalDevice otro) {
        return Double.compare(this.consumoElectrico, otro.consumoElectrico);
    }

    @Override
    public String toString() {
        return String.format("%s [ID: %s, Consumo: %.2fW]", nombre, id, consumoElectrico);
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        AgriculturalDevice otro = (AgriculturalDevice) obj;
        return id.equals(otro.id);
    }

    public abstract String detallesDelDispositivo();
}
