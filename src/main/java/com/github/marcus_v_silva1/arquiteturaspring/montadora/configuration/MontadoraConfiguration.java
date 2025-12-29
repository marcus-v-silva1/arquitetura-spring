package com.github.marcus_v_silva1.arquiteturaspring.montadora.configuration;


import com.github.marcus_v_silva1.arquiteturaspring.montadora.Motor;
import com.github.marcus_v_silva1.arquiteturaspring.montadora.TipoMotor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;


@Configuration
public class MontadoraConfiguration {

    @Bean(name = "motorTurbo")
    @Primary
    public Motor motorTurbo(){
        var motor = new Motor();
        motor.setCavalos(120);
        motor.setCilindros(8);
        motor.setLitragem(30.0);
        motor.setModelo("XPTO-0");
        motor.setTipo(TipoMotor.TURBO);

        return motor;
    }

    @Bean(name = "motorEletrico")
    public Motor motorEletrico(){
        var motor = new Motor();
        motor.setCavalos(139);
        motor.setCilindros(12);
        motor.setLitragem(34.0);
        motor.setModelo("XPX-23");
        motor.setTipo(TipoMotor.ELETRICO);

        return motor;
    }

    @Bean(name = "motorAspirado")
    public Motor motorAspirado(){
        var motor = new Motor();
        motor.setCavalos(230);
        motor.setCilindros(10);
        motor.setLitragem(40.0);
        motor.setModelo("PED-X2");
        motor.setTipo(TipoMotor.ASPIRADO);

        return motor;
    }
}
