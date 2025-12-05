package q1;

public class Veterinario {
    public void examinar(Animal animal1) {
        System.out.println("Examinando os animais: ");

        System.out.println(animal1.getNome() + " com " + animal1.getIdd() + " anos está sendo examinado!");
        animal1.emitirSom();
    }
}
