package model;

import config.ConfigSingleton;

import java.util.Observable;

public class Pis extends Observable implements Imposto{
    private float aliquota = Float.parseFloat(ConfigSingleton.getInstance().getProperty("aliquota"));
    private float valorPis;


    @Override
    public void calcularImposto(float valor) {
        setChanged();
        valorPis = valor * aliquota;
        notifyObservers(valorPis);
    }

    public float getValorPis() {
        return valorPis;
    }
}
