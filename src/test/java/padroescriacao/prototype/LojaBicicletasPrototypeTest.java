package padroescriacao.prototype;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LojaBicicletasPrototypeTest {

    @Test
    public void deveClonarBicicletaMountainBike() {
        LojaBicicletas loja = new LojaBicicletas();

        Bicicleta bicicleta = loja.criarBicicletaPersonalizada("mountain", "Preta", 2500.00);

        assertEquals("Mountain Bike Aro 29", bicicleta.getModelo());
        assertEquals("Mountain Bike", bicicleta.getTipo());
        assertEquals("Preta", bicicleta.getCor());
        assertEquals(2500.00, bicicleta.getValor());
    }

    @Test
    public void deveCriarObjetosDiferentesAPartirDoMesmoPrototipo() {
        LojaBicicletas loja = new LojaBicicletas();

        Bicicleta bicicleta1 = loja.criarBicicletaPersonalizada("mountain", "Preta", 2500.00);
        Bicicleta bicicleta2 = loja.criarBicicletaPersonalizada("mountain", "Verde", 2650.00);

        assertNotSame(bicicleta1, bicicleta2);
        assertEquals("Preta", bicicleta1.getCor());
        assertEquals("Verde", bicicleta2.getCor());
    }

    @Test
    public void deveAlterarCloneSemAlterarOutroClone() {
        LojaBicicletas loja = new LojaBicicletas();

        Bicicleta original = loja.criarBicicletaPersonalizada("urbana", "Azul", 1800.00);
        Bicicleta clone = (Bicicleta) original.clonar();

        clone.setCor("Amarela");
        clone.setValor(1950.00);

        assertEquals("Azul", original.getCor());
        assertEquals(1800.00, original.getValor());
        assertEquals("Amarela", clone.getCor());
        assertEquals(1950.00, clone.getValor());
    }

    @Test
    public void deveClonarBicicletaSpeed() {
        LojaBicicletas loja = new LojaBicicletas();

        Bicicleta bicicleta = loja.criarBicicletaPersonalizada("speed", "Branca", 4300.00);

        assertEquals("Speed Bike Carbon", bicicleta.getModelo());
        assertEquals("Speed", bicicleta.getTipo());
        assertEquals("Branca", bicicleta.getCor());
        assertEquals(4300.00, bicicleta.getValor());
    }

    @Test
    public void deveRetornarErroParaPrototipoInexistente() {
        LojaBicicletas loja = new LojaBicicletas();

        assertThrows(IllegalArgumentException.class,
                () -> loja.criarBicicletaPersonalizada("infantil", "Rosa", 900.00));
    }

    @Test
    public void deveCarregarTresPrototiposPadrao() {
        LojaBicicletas loja = new LojaBicicletas();

        assertEquals(3, loja.getCatalogo().getQuantidadePrototipos());
    }
}
