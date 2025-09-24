package com.example.math2.Service;

public class Operazione {

    private double a;
    private double b;

    // Costruttore vuoto (richiesto da Spring Boot per la deserializzazione JSON)
    public Operazione() {}

    // Costruttore con parametri
    public Operazione(double a, double b) {
        this.a = a;
        this.b = b;
    }

    // Metodi Getter e Setter per l'attributo 'a'
    public double getA() {
        return a;
    }

    public void setA(double a) {
        this.a = a;
    }

    // Metodi Getter e Setter per l'attributo 'b'
    public double getB() {
        return b;
    }

    public void setB(double b) {
        this.b = b;
    }
}