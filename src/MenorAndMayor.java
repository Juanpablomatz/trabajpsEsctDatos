public class MenorAndMayor {
    public static void main(String[] args)  {
        int array[] = {23,49,14};
        int menor = 0;
        int mayor = 0; 
        for (int i = 0; i < array.length; i++) {
            if (array[i] > menor) {
                menor = array[i];
            }
            if (array[i] < mayor) {
                mayor = array[i];
            }
        }
        System.out.println("El numero mayor es: " + menor);
        System.out.println("El numero menor es: " + mayor);
    }
}   
