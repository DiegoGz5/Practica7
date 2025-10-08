public class SensorPresion extends Sensor {
    private double valorActual;

    public SensorPresion(String modelo, String fabricante, double consumoEnergia, String unidadMedida) {
        super(modelo, fabricante, consumoEnergia, unidadMedida);
        this.valorActual = 0.0;
    }

    @Override
    public double leerValor() {
        System.out.println("Leyendo presión...");
        valorActual = 900.0 + Math.random() * 200.0; // Valor entre 900.0 y 1100.0
        System.out.println("Presión actual: " + valorActual + " " + getUnidadMedida());
        return valorActual;
    }
}
