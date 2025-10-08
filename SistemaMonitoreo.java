import java.util.ArrayList;

public class SistemaMonitoreo {
    public static void main(String[] args) {
        // Contenedor de sensores (polimorfismo: todos son tipo Sensor)
        ArrayList<Sensor> listaSensores = new ArrayList<>();

        
        // Instanciar 2 de cada tipo
        listaSensores.add(new SensorTemperatura("DHT11-01", "Toshiba", 0.5, "°C"));
        listaSensores.add(new SensorTemperatura("DHT11-02", "Toshiba", 0.5, "°C"));

        listaSensores.add(new SensorPresion("GHO280-01", "Dell", 0.3, "hPa"));
        listaSensores.add(new SensorPresion("GHO280-02", "Dell", 0.3, "hPa"));

        listaSensores.add(new SensorAceleracion("GGZ6050-01", "Cisco", 0.6, "m/s^2"));
        listaSensores.add(new SensorAceleracion("GGZ6050-02", "Cisco", 0.6, "m/s^2"));


        // Iterar sobre los sensores y ejecutar métodos (polimorfismo)
        for (Sensor s : listaSensores) {
            System.out.println("--------------------------------------------------");
            // Mostrar información básica (método heredado)
            System.out.println(s.obtenerEstado());

            // Encender (heredado de DispositivoElectronico)
            s.encender();

            // Calibrar (de Sensor)
            s.calibrar();

            double lectura = s.leerValor();

            // Mostrar resultado de la lectura
            System.out.println("Resultado de lectura: " + lectura + " " + s.getUnidadMedida());

            System.out.println();
        }

        System.out.println("Fin de la ejecución de SistemaMonitoreo.");
    }
}
