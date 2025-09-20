public class Suma {
    static int sumarNumeros(int n) {
        int total;
        if (n <= 0) {
            total = 0;
        } else {
            total = n + sumarNumeros(n - 1);
        }
        return total;
    }

    public static void main(String[] args) {
        int numero = 5;
        int suma = sumarNumeros(numero);
        System.out.println("Resultado: " + suma);
    }
}

