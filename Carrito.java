package trabajo3;

public class Carrito extends Carro {
    public Carrito(String nombre, String placa, String color) {
        super(nombre, placa, color);
    }

    @Override
    public void acelerar() {
        System.out.println("El carrito acelera chimbita. ");
    }
}
