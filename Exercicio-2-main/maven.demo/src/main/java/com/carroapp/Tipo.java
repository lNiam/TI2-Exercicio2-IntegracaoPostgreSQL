package com.carroapp;

public class Tipo {
    private int id;
    private String marca;
    private String modelo;
    private int ano;

    public Tipo() {
        this.id = -1;
        this.marca = "";
        this.modelo = "";
        this.ano = 0;
    }

    public Tipo(int id, String marca, String modelo, int ano) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    @Override
    public String toString() {
        return "Tipo [id=" + id + ", marca=" + marca + ", modelo=" + modelo + ", ano=" + ano + "]";
    }
}
