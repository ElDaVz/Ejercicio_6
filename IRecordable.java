package ejercicio_6;
import java.util.List;
public interface IRecordable {

    public String registrarEvento(String evento);

    public List<String> obtenerHistorial();
}
