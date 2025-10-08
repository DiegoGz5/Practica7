public class SensorAceleracion extends Sensor {
    private double valorEjeX;
    private double valorEjeY;
    private double valorEjeZ;

    public SensorAceleracion(String modelo, String fabricante, double consumoEnergia, String unidadMedida) {
        super(modelo, fabricante, consumoEnergia, unidadMedida);
        this.valorEjeX = 0.0;
        this.valorEjeY = 0.0;
        this.valorEjeZ = 0.0;
    }

    @Override
    public double leerValor() {
        System.out.println("Leyendo aceleración en los tres ejes...");
        valorEjeX = -2.0 + Math.random() * 4.0; // valores simulados entre -2 y 2
        valorEjeY = -2.0 + Math.random() * 4.0;
        valorEjeZ = -2.0 + Math.random() * 4.0;

        System.out.printf("Eje X: %.2f %s, Eje Y: %.2f %s, Eje Z: %.2f %s%n",
                          valorEjeX, getUnidadMedida(), valorEjeY, getUnidadMedida(), valorEjeZ, getUnidadMedida());

        double magnitud = Math.sqrt(
            Math.pow(valorEjeX, 2) +
            Math.pow(valorEjeY, 2) +
            Math.pow(valorEjeZ, 2)
        );

        System.out.println("Magnitud resultante: " + magnitud + " " + getUnidadMedida());
        return magnitud;
    }
}
