package com.pt2.listazakupyrecycleapu;

public class Produkt {
    private String nazwa;
    private boolean czykupione;

    public boolean isCzykupione() {
        return czykupione;
    }

    public void setCzykupione(boolean czykupione) {
        this.czykupione = czykupione;
    }

    public String getNazwa() {
        return nazwa;
    }

    public void setNazwa(String nazwa) {
        this.nazwa = nazwa;
    }

    public Produkt(String nazwa) {
        this.nazwa = nazwa;
        czykupione=false;
    }

    @Override
    public String toString() {
        return nazwa;
    }
}
