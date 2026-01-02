package value;

import enums1.DiaSemana;

public class TesteEnum {
    public static void main(String[] args) {

        DiaSemana [] dia = DiaSemana.values();

        for(int i =0; i< dia.length; i++){
            System.out.println(dia [i]);
        }

        for (DiaSemana dias : DiaSemana.values());
        System.out.println(dia);
    }
}
