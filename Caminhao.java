
 
 
 //Vinicius Marques Batista
 package veiculos;

public class Caminhao extends veiculos {

    private double capacidadeCarga; // em toneladas

    public Caminhao(double valor, double capacidadeCarga) {
        super(valor);
        this.capacidadeCarga = capacidadeCarga;
    }

    public double getCapacidadeCarga() {
        return capacidadeCarga;
    }

    public void setCapacidadeCarga(double capacidadeCarga) {
        this.capacidadeCarga = capacidadeCarga;
    }

    @Override
    public double calcularIpva() {
        if (capacidadeCarga <= 5) {
            return getValor() * 0.02; // 2% se <= 5 toneladas
        } else {
            return getValor() * 0.03; // 3% se > 5 toneladas
        }
    }
}


