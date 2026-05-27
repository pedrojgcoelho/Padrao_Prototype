package padroescriacao.prototype;

public class Bicicleta implements BicicletaPrototype {

    private String modelo;
    private String tipo;
    private String quadro;
    private int aro;
    private String cor;
    private String freio;
    private String cambio;
    private boolean suspensao;
    private double valor;

    public Bicicleta(String modelo, String tipo, String quadro, int aro, String cor,
                     String freio, String cambio, boolean suspensao, double valor) {
        this.modelo = modelo;
        this.tipo = tipo;
        this.quadro = quadro;
        this.aro = aro;
        this.cor = cor;
        this.freio = freio;
        this.cambio = cambio;
        this.suspensao = suspensao;
        this.valor = valor;
    }

    public Bicicleta(Bicicleta bicicleta) {
        this.modelo = bicicleta.modelo;
        this.tipo = bicicleta.tipo;
        this.quadro = bicicleta.quadro;
        this.aro = bicicleta.aro;
        this.cor = bicicleta.cor;
        this.freio = bicicleta.freio;
        this.cambio = bicicleta.cambio;
        this.suspensao = bicicleta.suspensao;
        this.valor = bicicleta.valor;
    }

    @Override
    public BicicletaPrototype clonar() {
        return new Bicicleta(this);
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getTipo() {
        return tipo;
    }

    public String getQuadro() {
        return quadro;
    }

    public int getAro() {
        return aro;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getFreio() {
        return freio;
    }

    public String getCambio() {
        return cambio;
    }

    public boolean isSuspensao() {
        return suspensao;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getResumo() {
        return modelo + " - " + tipo + " - Aro " + aro + " - Cor " + cor + " - R$ " + valor;
    }
}
