package calculadora;

public class Calculadora {

    enum Operacao {

        SOMAR("+") {
            @Override
            public double executaOperacao(double x, double y) {
                return x + y;
            }
        },

        SUBTRAIR("-") {
            @Override
            public double executaOperacao(double x, double y) {
                return x - y;
            }
        },

        MULTIPLICAR("*") {
            @Override
            public double executaOperacao(double x, double y) {
                return x * y;
            }
        },

        DIVIDIR("/") {
            @Override
            public double executaOperacao(double x, double y) {
                return x / y;
            }
        };

        private String simbolo;

        Operacao(String simbolo) {
            this.simbolo = simbolo;
        }

        @Override
        public String toString() {
            return this.simbolo;
        }

        public abstract double executaOperacao(double x, double y);
    }

    public static void main(String[] args) {

        double a = 10;
        double b = 2;

        for (Operacao op : Operacao.values()) {
            System.out.println(a + " " + op + " " + b + " = " + op.executaOperacao(a, b));
        }
    }
}
