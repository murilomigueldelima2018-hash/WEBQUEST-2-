
//Rich Alisson Teixeira de Souza
//José Isaac Gouveia Alves
package veiculos;

public class Moto extends veiculos {

    
 public Moto(double valor) {
     super(valor);
     
  }

    int cilindradas;

    public int getCilindradas() {
        return cilindradas;
    }

    public void setCilindradas(int cilindradas) {
        this.cilindradas = cilindradas;
    }
 @Override
            public double calcularIpva(){
                return getValor() * 0.025;
                
                
            }
}
