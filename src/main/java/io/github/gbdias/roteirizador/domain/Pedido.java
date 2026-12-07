package io.github.gbdias.roteirizador.domain;

public class Pedido {
    private Cliente cliente;
    private double peso;
    private double volume;

    public Pedido(Cliente cliente, double peso, double volume){
        this.cliente = cliente;
        this.peso = peso;
        this.volume = volume;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getVolume() {
        return volume;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }
}
