public abstract class Sensor extends DispositivoElectronico {
    // Atributos
    private String unidadMedida;
    private boolean estaCalibrado;

    // Constructor
    public Sensor(String modelo, String fabricante, double consumoEnergia, String unidadMedida) {
        super(modelo, fabricante, consumoEnergia); // Llama al constructor de la clase base
        this.unidadMedida = unidadMedida;
        this.estaCalibrado = false; // Por defecto no está calibrado
    }

    // Método para calibrar el sensor
    public void calibrar() {
        estaCalibrado = true;
        System.out.println("El sensor " + obtenerModelo() + " ha sido calibrado correctamente.");
    }

    // Método abstracto: las subclases deben implementarlo
    public abstract double leerValor();

    // Getters opcionales para acceder a los atributos
    public String getUnidadMedida() {
        return unidadMedida;
    }

    public boolean getEstaCalibrado() {
        return estaCalibrado;
    }

    // Método auxiliar para obtener el modelo (como el atributo es privado en la base)
    protected String obtenerModelo() {
        // No existe getter en la clase base, así que este método accede al modelo indirectamente
        return this.obtenerEstado().split(",")[0].replace("Modelo: ", "");
    }
}