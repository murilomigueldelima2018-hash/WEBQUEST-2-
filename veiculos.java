

//Murilo Miguel de Lima

package veiculos;

public class veiculos {
    private String placa;
    private String marca;
    private String modelo;
    private int ano;
    private double valor;


    public String getPlaca() {
        return placa;
    }
    public void setPlaca(String placa) {
        this.placa = placa;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public int getAno() {
        return ano;
    }
    public void setAno(int ano) {
        this.ano = ano;
    }
    public double getValor() {
        return valor;
    }
    public void setValor(double valor) {
        this.valor = valor;
    }
    
 


    // Construtor
    public veiculos(double valor) {
        this.valor = valor;
    }

    // Método que calcula o IPVA (4% do valor do veículo)
    public double calcularIpva() {
        return valor * 0.04;
    }

    }



