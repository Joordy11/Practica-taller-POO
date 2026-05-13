public class Pato extends Animal implements Volador, Nadador{
    public Pato(String nombre, int edad) {
        super(nombre, edad);
    }
    @Override
    public void nadar() {
        System.out.println("El "+nombre+" Nada");

    }

    @Override
    public void hacerSonido() {
        System.out.println("Hace aaaaaa");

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
    public void volar() {
        System.out.println("el "+ nombre +"Vuela");

    }



}
