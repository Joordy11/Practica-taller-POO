public class Pinguino extends Animal implements Nadador {
    public Pinguino(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void hacerSonido() {
        System.out.println("Hace ffffff");
    }
    @Override
    public void informacion() {
        System.out.println("==================================");
        System.out.println("El "+nombre+" tiene "+edad+" años");
        hacerSonido();
        nadar();
        System.out.println("==================================");
    }
    @Override
    public void nadar() {
        System.out.println("el "+ nombre +" Nada");

    }
}
