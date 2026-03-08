package org.zoser.banco;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

@Entity
public class Conta extends PanacheEntity {
    public String numero;
    public Double saldo;
    public String cliente;

    public static Conta buscaPorNumero(String numero){
        return find("numero", numero).firstResult();
    }
}