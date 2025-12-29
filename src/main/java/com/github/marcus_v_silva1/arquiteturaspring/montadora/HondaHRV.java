package com.github.marcus_v_silva1.arquiteturaspring.montadora;

public class HondaHRV extends Carro{
    public HondaHRV(Motor motor) {
        super(motor);
        setCor(Color.PRETO);
        setModelo("HRV");
        setMontadora(Montadora.HONDA);

    }
}
