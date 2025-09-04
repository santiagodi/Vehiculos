public class Main {
    public static void main(String[] args) {
        Carro car = new Carro("Toyota", "2000", 4);
        Moto mt = new Moto("Nkd", "2025", 125);

        car.mostrarInfo();
        System.out.println("");
        mt.mostrarInfo();
    }
}
