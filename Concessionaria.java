//ALUNOS: Vinicius Marques Batista
//Murilo Miguel de Lima
//José Isaac Gouveia Alves
//Rich Alisson Teixeira de Souza



package veiculos;

import java.util.ArrayList;

public class Concessionaria {
    public static void main(String[] args) {

        ArrayList<veiculos> lista = new ArrayList<>();

        Carro c1 = new Carro(75000, 4);
        c1.setMarca("Fiat");
        c1.setModelo("Argo");
        c1.setAno(2022);
        c1.setPlaca("ABC-1234");
        lista.add(c1);

        Carro c2 = new Carro(85000, 4);
        c2.setMarca("Chevrolet");
        c2.setModelo("Onix");
        c2.setAno(2023);
        c2.setPlaca("DEF-5678");
        lista.add(c2);

        Carro c3 = new Carro(150000, 4);
        c3.setMarca("Toyota");
        c3.setModelo("Corolla");
        c3.setAno(2024);
        c3.setPlaca("GHI-9012");
        lista.add(c3);

        Moto m1 = new Moto(15000);
        m1.setMarca("Honda");
        m1.setModelo("CG 160");
        m1.setAno(2021);
        m1.setPlaca("JKL-3456");
        m1.setCilindradas(160);
        lista.add(m1);

        Moto m2 = new Moto(22000);
        m2.setMarca("Yamaha");
        m2.setModelo("XTZ 250");
        m2.setAno(2022);
        m2.setPlaca("MNO-7890");
        m2.setCilindradas(250);
        lista.add(m2);

        Caminhao cam1 = new Caminhao(300000, 4.5);
        cam1.setMarca("Volvo");
        cam1.setModelo("VM 270");
        cam1.setAno(2020);
        cam1.setPlaca("PQR-1111");
        lista.add(cam1);

        Caminhao cam2 = new Caminhao(500000, 8);
        cam2.setMarca("Scania");
        cam2.setModelo("R450");
        cam2.setAno(2021);
        cam2.setPlaca("STU-2222");
        lista.add(cam2);

        System.out.println("VEICULOS CADASTRADOS:");
        System.out.println("");

        for (veiculos v : lista) {
            System.out.println("Placa: " + v.getPlaca());
            System.out.println("Marca: " + v.getMarca());
            System.out.println("Modelo: " + v.getModelo());
            System.out.println("Ano: " + v.getAno());
            System.out.println("Valor: " + v.getValor());
            System.out.println("IPVA: " + v.calcularIpva());

            if (v instanceof Carro) {
                Carro car = (Carro) v;
                System.out.println("Tipo: Carro");
                System.out.println("Portas: " + car.getNumeroPortas());
            }

            if (v instanceof Moto) {
                Moto mot = (Moto) v;
                System.out.println("Tipo: Moto");
                System.out.println("Cilindradas: " + mot.getCilindradas());
            }

            if (v instanceof Caminhao) {
                Caminhao cam = (Caminhao) v;
                System.out.println("Tipo: Caminhao");
                System.out.println("Capacidade: " + cam.getCapacidadeCarga());
            }

            System.out.println("===================================");
        }
    }
}
