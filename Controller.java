package ejercicio_6;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class Controller {
    private List<AgriculturalDevice> catalogoDispositivos;
    private ConsoleView vista;

    // Constructor
    public Controller(ConsoleView v) {
        this.vista = v;
        this.catalogoDispositivos = new ArrayList<>();
    }

    // Método init: Arranca el sistema
    public void init() {
        cargarCatalogoInicial();
        vista.mostrarMensaje("Sistema iniciado correctamente.");
        vista.mostrarMensaje("Catálogo cargado con " + catalogoDispositivos.size() + " dispositivos.");
        vista.mostrarSeparador();
        ejecutarMenuPrincipal();
    }

    private void ejecutarMenuPrincipal() {
        boolean ejecutando = true;
        
        while (ejecutando) {
            int opcion = vista.mostrarMenu();
            
            switch (opcion) {
                case 1:
                    listarTodos();
                    break;
                case 2:
                    buscarDispositivo();
                    break;
                case 3:
                    ordenarPorConsumo();
                    break;
                case 0:
                    vista.mostrarMensaje("Saliendo del sistema...");
                    ejecutando = false;
                    break;
                default:
                    vista.mostrarError("Opción inválida");
            }
            
            if (ejecutando) {
                vista.mostrarSeparador();
            }
        }
        
        vista.cerrar();
    }

    // Listar todos los dispositivos
    private void listarTodos() {
        vista.mostrarMensaje("\n=== LISTADO COMPLETO DE DISPOSITIVOS ===");
        vista.mostrarListaDispositivos(catalogoDispositivos);
    }

    // Buscar dispositivo (con submenu)
    private void buscarDispositivo() {
        vista.mostrarMensaje("\n=== BÚSQUEDA DE DISPOSITIVOS ===");
        vista.mostrarMensaje("1. Buscar por ID");
        vista.mostrarMensaje("2. Buscar por Nombre");
        
        int opcion = vista.solicitarOpcion();
        
        switch (opcion) {
            case 1:
                buscarPorId();
                break;
            case 2:
                buscarPorNombre();
                break;
            default:
                vista.mostrarError("Opción inválida");
        }
    }

    // Buscar por ID (overloading)
    private void buscarPorId() {
        String id = vista.solicitarId();
        AgriculturalDevice dispositivo = buscar(id);
        
        if (dispositivo != null) {
            vista.mostrarMensaje("\n✓ Dispositivo encontrado:");
            vista.mostrarDetallesDispositivo(dispositivo);
            mostrarCapacidades(dispositivo);
        } else {
            vista.mostrarError("No se encontró dispositivo con ID: " + id);
        }
    }

    // Buscar por nombre (overloading)
    private void buscarPorNombre() {
        String nombre = vista.solicitarNombre();
        List<AgriculturalDevice> encontrados = buscar(nombre, true);
        
        if (!encontrados.isEmpty()) {
            vista.mostrarMensaje("\n✓ Se encontraron " + encontrados.size() + " dispositivo(s):");
            vista.mostrarListaDispositivos(encontrados);
        } else {
            vista.mostrarError("No se encontraron dispositivos con nombre: " + nombre);
        }
    }

    // Overloading: Buscar por ID
    private AgriculturalDevice buscar(String id) {
        for (AgriculturalDevice dispositivo : catalogoDispositivos) {
            if (dispositivo.getId().equalsIgnoreCase(id)) {
                return dispositivo;
            }
        }
        return null;
    }

    private List<AgriculturalDevice> buscar(String nombre, boolean usarNombre) {
        List<AgriculturalDevice> encontrados = new ArrayList<>();
        
        for (AgriculturalDevice dispositivo : catalogoDispositivos) {
            if (dispositivo.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                encontrados.add(dispositivo);
            }
        }
        
        return encontrados;
    }

    // Ordenar por consumo
    private void ordenarPorConsumo() {
        vista.mostrarMensaje("\n=== ORDENAR POR CONSUMO ELÉCTRICO ===");
        vista.mostrarMensaje("1. Ascendente (menor a mayor)");
        vista.mostrarMensaje("2. Descendente (mayor a menor)");
        
        int opcion = vista.solicitarOpcion();
        
        List<AgriculturalDevice> ordenados;
        
        if (opcion == 1) {
            ordenados = ordenar(true);
            vista.mostrarMensaje("\n✓ Dispositivos ordenados (Ascendente):");
        } else if (opcion == 2) {
            ordenados = ordenar(false);
            vista.mostrarMensaje("\n✓ Dispositivos ordenados (Descendente):");
        } else {
            vista.mostrarError("Opción inválida");
            return;
        }
        
        vista.mostrarListaDispositivos(ordenados);
    }

    // Overloading: Ordenar con dirección específica
    private List<AgriculturalDevice> ordenar(boolean ascendente) {
        List<AgriculturalDevice> copia = new ArrayList<>(catalogoDispositivos);
        Collections.sort(copia);
        
        if (!ascendente) {
            Collections.reverse(copia);
        }
        
        return copia;
    }

    // Mostrar capacidades del dispositivo (interfaces implementadas)
    private void mostrarCapacidades(AgriculturalDevice dispositivo) {
        vista.mostrarMensaje("\n--- Capacidades del Dispositivo ---");
        
        if (dispositivo instanceof IMeasurable) {
            vista.mostrarMensaje("✓ Medible: " + ((IMeasurable) dispositivo).getTipoMedicion());
        }
        
        if (dispositivo instanceof IActionable) {
            IActionable accionable = (IActionable) dispositivo;
            vista.mostrarMensaje("✓ Accionable: " + String.join(", ", accionable.getAccionesDisponibles()));
        }
        
        if (dispositivo instanceof IRecordable) {
            IRecordable registrable = (IRecordable) dispositivo;
            List<String> historial = registrable.obtenerHistorial();
            vista.mostrarMensaje("✓ Registrable: " + historial.size() + " eventos en historial");
        }
    }

    // Cargar catálogo inicial (tu código, sin cambios)
    private void cargarCatalogoInicial() {
        // ... (tu código actual está bien)
        
        // ========== SENSORES DE SUELO (3) ==========
        
        SoilSensor sensor1 = new SoilSensor(
            "SS001",
            "Sensor Humedad Parcela A",
            "AgriTech Solutions",
            5.5,
            "Parcela A - Zona Norte",
            "ST-H100",
            30.0,
            "Humedad"
        );
        sensor1.setValorActual(65.5);
        sensor1.registrarEvento("Sensor instalado y calibrado");
        catalogoDispositivos.add(sensor1);
        
        SoilSensor sensor2 = new SoilSensor(
            "SS002",
            "Sensor pH Parcela B",
            "SoilPro International",
            6.0,
            "Parcela B - Zona Sur",
            "SP-PH200",
            25.0,
            "pH"
        );
        sensor2.setValorActual(6.8);
        sensor2.registrarEvento("Instalación completada");
        sensor2.registrarEvento("Primera medición registrada");
        catalogoDispositivos.add(sensor2);
        
        SoilSensor sensor3 = new SoilSensor(
            "SS003",
            "Sensor Temperatura Suelo C",
            "AgriTech Solutions",
            5.0,
            "Parcela C - Invernadero",
            "ST-T150",
            35.0,
            "Temperatura"
        );
        sensor3.setValorActual(22.3);
        sensor3.registrarEvento("Sensor activado en invernadero");
        catalogoDispositivos.add(sensor3);
        
        WeatherStation estacion1 = new WeatherStation(
            "WS001",
            "Estación Meteorológica Central",
            "WeatherMax Pro",
            150.0,
            "Centro de Operaciones",
            "WM-500X"
        );
        estacion1.setTemperatura(28.5);
        estacion1.setHumedad(72.0);
        estacion1.setVelocidadViento(15.3);
        estacion1.setPrecipitacion(0.0);
        estacion1.registrarEvento("Estación inicializada");
        estacion1.registrarEvento("Calibración automática completada");
        catalogoDispositivos.add(estacion1);
        
        WeatherStation estacion2 = new WeatherStation(
            "WS002",
            "Estación Norte",
            "WeatherMax Pro",
            150.0,
            "Zona Norte - Campo Abierto",
            "WM-500X"
        );
        estacion2.setTemperatura(26.8);
        estacion2.setHumedad(68.5);
        estacion2.setVelocidadViento(12.7);
        estacion2.setPrecipitacion(2.5);
        estacion2.registrarEvento("Sistema operativo");
        catalogoDispositivos.add(estacion2);
        
        IrrigationDrone dronRiego1 = new IrrigationDrone(
            "ID001",
            "Dron Irrigador Alpha",
            "DroneTech Industries",
            500.0,
            "Hangar A",
            "DT-X1-IR",
            50.0,
            45,
            2000.0
        );
        dronRiego1.registrarEvento("Dron registrado en sistema");
        dronRiego1.registrarEvento("Inspección pre-vuelo completada");
        dronRiego1.ejecutarAccion("despegar");
        dronRiego1.ejecutarAccion("aterrizar");
        catalogoDispositivos.add(dronRiego1);
        
        IrrigationDrone dronRiego2 = new IrrigationDrone(
            "ID002",
            "Dron Irrigador Beta",
            "DroneTech Industries",
            500.0,
            "Hangar B",
            "DT-X1-IR",
            50.0,
            45,
            2000.0
        );
        dronRiego2.registrarEvento("Dron operativo");
        catalogoDispositivos.add(dronRiego2);
        
        MonitoringDrone dronMonitoreo = new MonitoringDrone(
            "MD001",
            "Dron Inspector Multiespectral",
            "AeroScan Technologies",
            450.0,
            "Hangar A",
            "AS-M200",
            "4K UHD",
            "Multiespectral",
            150.00
        );
        dronMonitoreo.setAlturaVuelo(50.0);
        dronMonitoreo.registrarEvento("Dron de monitoreo inicializado");
        dronMonitoreo.registrarEvento("Cámara multiespectral calibrada");
        dronMonitoreo.ejecutarAccion("despegar");
        dronMonitoreo.ejecutarAccion("capturar_imagen");
        dronMonitoreo.ejecutarAccion("aterrizar");
        catalogoDispositivos.add(dronMonitoreo);
        
        IrrigationValve valvula1 = new IrrigationValve(
            "IV001",
            "Válvula Principal Sector A",
            "HydroFlow Systems",
            25.0,
            "Sistema Central - Línea Principal",
            "HF-VP400",
            4.0,
            500.0
        );
        valvula1.registrarEvento("Válvula instalada");
        valvula1.registrarEvento("Prueba de presión exitosa");
        valvula1.ejecutarAccion("abrir");
        valvula1.ejecutarAccion("cerrar");
        catalogoDispositivos.add(valvula1);
        
        IrrigationValve valvula2 = new IrrigationValve(
            "IV002",
            "Válvula Secundaria Parcela B",
            "HydroFlow Systems",
            15.0,
            "Parcela B - Ramal 2",
            "HF-VS250",
            2.5,
            250.0
        );
        valvula2.registrarEvento("Instalación completada");
        valvula2.ejecutarAccion("abrir");
        catalogoDispositivos.add(valvula2);
        
        ClimateSensor sensorClima = new ClimateSensor(
            "CS001",
            "Sensor Temperatura Ambiente",
            75.00,
            "ClimatePro Analytics",
            "Área Central - Torre de Medición",
            "CP-T100",
            "Temperatura",
            -10.0,
            50.0
        );
        sensorClima.setValorActual(29.5);
        catalogoDispositivos.add(sensorClima);
    }
}