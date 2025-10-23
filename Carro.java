

//Murilo Miguel de Lima
package veiculos;
import veiculos.veiculos;

public class Carro extends veiculos {

    public Carro(double valor, int numeroPortas) {
        super(valor);
        this.numeroPortas= numeroPortas;
        
    }

    int numeroPortas;

    public int getNumeroPortas() {
        return numeroPortas;
    }

    public void setNumeroPortas(int numeroPortas) {
        this.numeroPortas = numeroPortas;

           
    }
           @Override
            public double calcularIpva(){
                return getValor() * 0.035;
                
                
            }
    
  }