public class SensorTemperatura extends Sensor {
    private double valorActual;

    public SensorTemperatura(String modelo, String fabricante, double consumoEnergia, String unidadMedida) {
        super(modelo, fabricante, consumoEnergia, unidadMedida);
        this.valorActual = 0.0;
    }

    @Override
    public double leerValor() {
        System.out.println("Leyendo temperatura...");
        valorActual = 20.0 + Math.random() * 15.0; // Valor entre 20.0 y 35.0
        System.out.println("Temperatura actual: " + valorActual + getUnidadMedida());
        return valorActual;
    }
}
