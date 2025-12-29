public class Quarto {

    private int numero;
    private String tipo;
    private double precoDiaria;
    private boolean ocupado;

    public Quarto(int numero, String tipo, double precoDiaria) {
        this.numero = numero;
        this.tipo = tipo;
        this.precoDiaria = precoDiaria;
        this.ocupado = false;
    }

    public int getNumero() {
        return numero;
    }

    public String getTipo() {
        return tipo;
    }

    public double getPrecoDiaria() {
        return precoDiaria;
    }

    public boolean isOcupado() {
        return ocupado;
    }

    public void ocupar() {
        this.ocupado = true;
    }

    @Override
    public String toString() {
        return "Quarto: " + numero +
               " | Tipo: " + tipo +
               " | Diária: R$" + precoDiaria +
               " | Status: " + (ocupado ? "Ocupado" : "Livre");
    }
}
