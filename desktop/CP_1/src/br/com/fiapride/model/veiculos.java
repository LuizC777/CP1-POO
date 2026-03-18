package br.com.fiapride.model;

public class veiculos {

    private String individuo;
    private String placa;
    private double gasolina;

    // GETTERS E SETTERS
    public String getIndividuo() {
        return individuo;
    }

    public void setIndividuo(String individuo) {
        this.individuo = individuo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public double getGasolina() {
        return gasolina;
    }

    public void setGasolina(double gasolina) {
        if (gasolina >= 0) {
            this.gasolina = gasolina;
        } else {
            System.out.println("Valor de gasolina inválido!");
        }
    }

    // MÉTODOS
    public void adicionarGasolina(double valor) {
        if (valor > 0) {
            gasolina += valor;
        }
    }

    public void gastarGasolina(double valor) {
        if (valor > 0 && gasolina >= valor) {
            gasolina -= valor;
        } else {
            System.out.println("Gasolina insuficiente!");
        }
    }
}