package org.principal;

import org.model.Marca;
import org.model.Modelo;
import org.model.StatusEnum;
import org.model.Veiculo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Principal {
    public static void main(String[] args) {


        Modelo mod1 = new Modelo(1, "VIRTUS", new Date(), 10);
        Modelo mod2 = new Modelo(2, "OPALA", new Date(), 5);
        List<Modelo> modelo = new ArrayList<>();
        modelo.add(mod1);
        modelo.add(mod2);
        mod1.setId(3);
        mod1.setNome("GOL");
        mod1.setAnoModelo(new Date());
        mod1.setQntModelo(45);

        Veiculo vei1 = new Veiculo(0, StatusEnum.ALUGADO, 0, "ABC 1342", "AAADAHSUYBAUBD", "1234556544", "BRACO", mod1);

        Marca marc1 = new Marca();
        System.out.println(marc1.toString());
        System.out.println(mod1.getId());
        System.out.println(mod1.getNome());
        System.out.println(mod1.getAnoModelo());
        System.out.println(mod1.getQntModelo());
        System.out.println(mod2.toString());
    }
}
