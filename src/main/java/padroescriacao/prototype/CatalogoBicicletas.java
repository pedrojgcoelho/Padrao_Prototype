package padroescriacao.prototype;

import java.util.HashMap;
import java.util.Map;

public class CatalogoBicicletas {

    private Map<String, BicicletaPrototype> prototipos;

    public CatalogoBicicletas() {
        this.prototipos = new HashMap<>();
        carregarPrototiposPadrao();
    }

    private void carregarPrototiposPadrao() {
        adicionarPrototipo("mountain", new Bicicleta(
                "Mountain Bike Aro 29",
                "Mountain Bike",
                "Alumínio",
                29,
                "Preta",
                "Freio a disco hidráulico",
                "Shimano 21 marchas",
                true,
                2500.00
        ));

        adicionarPrototipo("speed", new Bicicleta(
                "Speed Bike Carbon",
                "Speed",
                "Carbono",
                700,
                "Vermelha",
                "Freio ferradura",
                "Shimano Claris",
                false,
                4200.00
        ));

        adicionarPrototipo("urbana", new Bicicleta(
                "Bicicleta Urbana",
                "Urbana",
                "Aço",
                26,
                "Azul",
                "V-Brake",
                "Shimano 7 marchas",
                false,
                1800.00
        ));
    }

    public void adicionarPrototipo(String chave, BicicletaPrototype prototipo) {
        prototipos.put(chave, prototipo);
    }

    public BicicletaPrototype criarBicicleta(String chave) {
        BicicletaPrototype prototipo = prototipos.get(chave);

        if (prototipo == null) {
            throw new IllegalArgumentException("Protótipo não encontrado: " + chave);
        }

        return prototipo.clonar();
    }

    public int getQuantidadePrototipos() {
        return prototipos.size();
    }
}
