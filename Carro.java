public class Carro extends Vehiculo {
    Integer numPuertas;

    public Carro(String marca, String modelo, Integer numPuertas) {
        super(marca, modelo);
        this.numPuertas = numPuertas;
    }

    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("El numero de puertas es: " + numPuertas);
    }
}
