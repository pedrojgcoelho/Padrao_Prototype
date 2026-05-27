package padroescriacao.prototype;

public class LojaBicicletas {

    private CatalogoBicicletas catalogo;

    public LojaBicicletas() {
        this.catalogo = new CatalogoBicicletas();
    }

    public Bicicleta criarBicicletaPersonalizada(String chavePrototipo, String novaCor, double novoValor) {
        Bicicleta bicicleta = (Bicicleta) catalogo.criarBicicleta(chavePrototipo);
        bicicleta.setCor(novaCor);
        bicicleta.setValor(novoValor);
        return bicicleta;
    }

    public CatalogoBicicletas getCatalogo() {
        return catalogo;
    }
}
