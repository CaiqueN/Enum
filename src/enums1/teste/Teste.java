    package enums1.teste;

    import enums1.DiaSemana;
    import enums1.DiasDaSemanaConstantes;

    public class Teste {

        public static void main(String[] args) {

            usandoConstantes();
            System.out.println();
            usandoEnum();
            usandoEnums();
        }

        private static void usandoConstantes(){
            int segunda = DiasDaSemanaConstantes.SEGUNDA;
            int terca = DiasDaSemanaConstantes.TERCA;
            int quarta = DiasDaSemanaConstantes.QUARTA;
            int quinta = DiasDaSemanaConstantes.QUINTA;
            int sexta = DiasDaSemanaConstantes.SEXTA;
            int sabado = DiasDaSemanaConstantes.SABADO;
            int domingo = DiasDaSemanaConstantes.DOMINGO;

            System.out.println("Testes utilizando constantes do java ");
            imprimiDiaDaSemana(segunda);
            imprimiDiaDaSemana(terca);
            imprimiDiaDaSemana(quarta);
            imprimiDiaDaSemana(quinta);
            imprimiDiaDaSemana(sexta);
            imprimiDiaDaSemana(sabado);
            imprimiDiaDaSemana(domingo);

        }

        private static void usandoEnums () {
            DiaSemana segunda = DiaSemana.SEGUNDA;
            DiaSemana terca = DiaSemana.TERCA;
            DiaSemana quarta = DiaSemana.QUARTA;
            DiaSemana quinta = DiaSemana.QUINTA;
            DiaSemana sexta = DiaSemana.SEXTA;
            DiaSemana sabado = DiaSemana.SABADO;
            DiaSemana domingo = DiaSemana.DOMINGO;

            System.out.println("Utilizando enums no java");
            imprimiDiaDaSemana(segunda);
            imprimiDiaDaSemana(terca);
            imprimiDiaDaSemana(quarta);
            imprimiDiaDaSemana(quinta);
            imprimiDiaDaSemana(sexta);
            imprimiDiaDaSemana(sabado);
            imprimiDiaDaSemana(domingo);

        }

        private static void imprimiDiaDaSemana (DiaSemana dia) {

            switch (dia){
                case SEGUNDA:
                    System.out.println("Segunda-feira");
                    break;

                case TERCA:
                    System.out.println("Terça-feira");
                    break;

                case QUARTA:
                    System.out.println("Quarta-feira");
                    break;

                case QUINTA:
                    System.out.println("Quinta-feira");
                    break;

                case SEXTA:
                    System.out.println("Sexta-feira");
                    break;

                case SABADO:
                    System.out.println("Sábado");
                    break;

                case DOMINGO:
                    System.out.println("Domingo");
            }
        }

        private static void imprimiDiaDaSemana (int dia) {

            switch (dia){
                case 1:
                    System.out.println("Segunda-feira");
                    break;

                case 2:
                    System.out.println("Terça-feira");
                    break;

                case 3:
                    System.out.println("Quarta-feira");
                    break;

                case 4:
                    System.out.println("Quinta-feira");
                    break;

                case 5:
                    System.out.println("Sexta-feira");
                    break;

                case 6:
                    System.out.println("Sábado");
                    break;

                case 7:
                    System.out.println("Domingo");
            }
        }

        private static void usandoEnum(){
            DiaSemana segunda = DiaSemana.SEGUNDA;
            DiaSemana terca = DiaSemana.TERCA;
            DiaSemana quarta = DiaSemana.QUARTA;
            DiaSemana quinta = DiaSemana.QUINTA;
            DiaSemana sexta = DiaSemana.SEXTA;
            DiaSemana sabado = DiaSemana.SABADO;
            DiaSemana domingo  = DiaSemana.DOMINGO;
        }
    }

