import java.util.Arrays;

public class invertirArray {

    public static void main(String[] args) {
        
        int[] numeros = {1, 2, 3, 4, 5};
        
        System.out.println("Arreglo Original: " + Arrays.toString(numeros));

 

        int izquierda = 0;
        
        int derecha = numeros.length - 1;

        
        while (izquierda < derecha) {
            
       
            
         
            int temp = numeros[izquierda];
            
            
            numeros[izquierda] = numeros[derecha];
            
            
            numeros[derecha] = temp;

            
            izquierda++; 
            derecha--;   
        }
        
        System.out.println("Arreglo Invertido: " + Arrays.toString(numeros));
    }
}