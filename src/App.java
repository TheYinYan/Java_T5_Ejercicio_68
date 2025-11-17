public class App {
    public static void main(String[] args) throws Exception {
        long num = Long.parseLong(System.console().readLine("Por favor, introduzca un número: "));
        long aux = num * 10 + 1;
        long invertido = 0;
        int numDigito = 0;
        while (aux > 0) {
            int digito = (int) (aux % 10);
            invertido = invertido * 10 + digito;
            numDigito++;
            aux /= 10;
        }

        numDigito--;

        long numFin = 0;

        while (numDigito > 0) {
            int digito = (int) (invertido % 10);
            if (digito % 2 == 0) {
                digito++;
            } else {
                digito--;
            }
            numFin = numFin * 10 + digito;
            invertido/=10;
            numDigito--;
        }
        System.out.printf("Dislocando el %d sale el %d",num,numFin);
    }
}
