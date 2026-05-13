public class Leon extends Animal {

    public Leon(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void hacerSonido() {
        System.out.println("Hace grrr");
    }

    @Override
    public void informacion() {
        System.out.println("==================================");
        System.out.println("El "+nombre+" tiene "+edad+" años");
        hacerSonido();
        System.out.println("==================================");

    }
}
