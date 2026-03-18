package br.com.fiapride.main;

import br.com.fiapride.model.veiculos;

public class principal {
    public static void main(String[] args) {

        veiculos v1 = new veiculos();

        v1.setIndividuo("Carlos");
        v1.setPlaca("ABC-1234");
        v1.setGasolina(0);

        v1.adicionarGasolina(50);
        v1.gastarGasolina(30);

        System.out.println("Dono: " + v1.getIndividuo() +
                           " | Placa: " + v1.getPlaca() +
                           " | Gasolina: " + v1.getGasolina());
    }
}