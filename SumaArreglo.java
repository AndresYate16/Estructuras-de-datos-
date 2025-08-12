public class SumaArreglo {
   
    public static int calcularSuma(int[] arreglo) {
        int suma = 0;
        for (int numero : arreglo) {
            suma += numero;
        }
        return suma;
    }

    public static void main(String[] args) {
        int[] arreglo = {5, 10, 15, 20, 25, 30};
        int resultado = calcularSuma(arreglo);
        System.out.println("La suma es: " + resultado);
    }
}




