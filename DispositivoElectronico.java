public class DispositivoElectronico {
    //atributos
    private String modelo;
    private String fabricante;
    private double consumoEnergia;
    private boolean encendido;

    //constructor

    public DispositivoElectronico(String modelo, String fabricante, double consumoEnergia)
    {
    this.modelo=modelo;
    this.fabricante=fabricante;
    this.consumoEnergia=consumoEnergia;
    this.encendido=false; //apagado por default
    }

    //métodos

    public void encender()
    {
        encendido=true;
        System.out.println("el dispositivo " + modelo + " ha sido encendido");

    }

    public void apagar()
    {
        encendido=false;
        System.out.println("el dispositivo" + modelo + "ha sido apagado");
    }

    public String obtenerEstado() 
    {
        String estado;

        if (encendido){
            estado="Encendido";
        } else {
            estado="Apagado";
        }

        return "Modelo: " + modelo + ", Fabricante: " + fabricante + ", Consumo: " + consumoEnergia + "W" + ", Estado: " + estado;

    }
}
