public class ValorMaximoArreglo {
    public static void main(String[] args) {
        int[] arreglo = {3, 7, 2, 9, 5};
        int max = arreglo[0];

        for (int i = 1; i < arreglo.length; i++) {
            max = Math.max(max, arreglo[i]);
        }

        System.out.println("El valor máximo es: " + max);
    }
}
