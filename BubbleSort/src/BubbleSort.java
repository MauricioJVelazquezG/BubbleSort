import java.util.Arrays;

public class BubbleSort {
    public void sort(int [] arr){
        int n = arr.length;
        boolean swapped = false;

        for (int i = 0; i < n-1; i++) {

            swapped = false;
            for (int j = 0; j < n-1-i; j++) {
                
                if (arr[j] > arr[j+1]) {
                    //Se realiza el intercambio
                    int temp = arr[j];//Aqui vale 44
                    arr[j] = arr[j+1];//Aqui se intercambia el valor de las posiciones pero tienen el mismo valor 
                    arr[j+1] =temp;// se pasa el valor al temporal
                    swapped = true;
                }
            }
             if (swapped) {
                    break;
                }
        }
        
        System.out.println("Arreglo ordenado");
        System.out.println(Arrays.toString(arr));
    }

}