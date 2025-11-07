public class sumaPromedio {
    public static void main(String[] args) {
        int array[] = {10, 20, 30, 40, 50};
        int suma = 0;
        for (int i = 0; i < array.length; i++) {
            suma += array[i];
        }
        double promedio = (double) suma / array.length;
        System.out.println("La suma es: " + suma);
        System.out.println("El promedio es: " + promedio);
    }
}