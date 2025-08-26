package trabajo3;

public class Carrote extends Carro {
    public Carrote(String nombre, String placa, String color) {
        super(nombre, placa, color);
    }

    @Override
    public void acelerar() {
        System.out.println("El carrote acelera mejor y sirve pa todo.");
    }
}