package trabajo3;

public class Carro {
    private String nombre;
    private String placa;
    private String color;

    public Carro(String nombre, String placa, String color){
        this.nombre = nombre;
        this.placa = placa;
        this.color = color;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getColor(){
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void mostarInformacion() {
        System.out.println("los datos del vehiculo son estos 3, nombre: " + nombre + " placa: " + placa + " color: " + getColor());
    }

    public void acelerar() {
        System.out.println("El carro acelera normal. ");
    }
}
