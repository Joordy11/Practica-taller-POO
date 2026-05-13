import java.sql.SQLOutput;

public class Aguila extends Animal implements Volador{
    public Aguila(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void hacerSonido() {
        System.out.println("Hace aaaaaa");

    }

    @Override
    public void volar() {
        System.out.println("Vuela mas");

    }
    @Override
    public void informacion() {
        System.out.println("==================================");
        System.out.println("El "+nombre+" tiene "+edad+" años");
        hacerSonido();
        System.out.println("==================================");
    }
}
