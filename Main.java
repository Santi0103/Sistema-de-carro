package trabajo3;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Carrito mazda3 = new Carrito("mazda3", "XXX000", "Gris");
        Carro supra = new Carro("Supra", "123WF4", "Naranja");
        Carrote hilux = new Carrote("Hilux", "XYZ789", "Negra");

        supra.setColor("Verde Menta");

        ArrayList<Carro> lista = new ArrayList<>();
        lista.add(mazda3);
        lista.add(supra);
        lista.add(hilux);

        for (Carro c : lista) {
            System.out.println();
            System.out.println("-----");
            c.mostarInformacion();
            c.acelerar(); 
            System.out.println("-----");
        }
    }
}
