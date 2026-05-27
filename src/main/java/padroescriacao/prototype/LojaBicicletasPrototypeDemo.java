package padroescriacao.prototype;

public class LojaBicicletasPrototypeDemo {

    public static void main(String[] args) {
        LojaBicicletas loja = new LojaBicicletas();

        Bicicleta mountainPreta = loja.criarBicicletaPersonalizada("mountain", "Preta", 2500.00);
        Bicicleta mountainVerde = loja.criarBicicletaPersonalizada("mountain", "Verde", 2650.00);
        Bicicleta speedBranca = loja.criarBicicletaPersonalizada("speed", "Branca", 4300.00);

        System.out.println(mountainPreta.getResumo());
        System.out.println(mountainVerde.getResumo());
        System.out.println(speedBranca.getResumo());

        System.out.println("Objetos diferentes? " + (mountainPreta != mountainVerde));
    }
}
