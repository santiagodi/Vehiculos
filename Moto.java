public class Moto extends Vehiculo {
    Integer cilindraje;

    public Moto(String marca, String modelo, Integer cilindraje) {
        super(marca, modelo);
        this.cilindraje = cilindraje;
    }
        
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("El cilindraje es: " + cilindraje);
    }
}
