package clase1;
public class clase1_1 {
    public static void main(String[] args) {
        int[] arr = {12, 23, 34, 15, 18, 21, 22, 45, 67};
        int[] result = filtrarElementosMayoresQue(arr, 21);
        for (int i=0;i<result.length;i++) {
            System.out.print(result[i] + " ");
        }
    }

    public static int[] filtrarElementosMayoresQue(int[] arr, int limite) {
        int count = 0;
        for (int i=0;i<arr.length;i++) {
            if (arr[i] > limite) {
                count++;
            }
        }
        

        int[] result = new int[count];
        int index = 0;
        for (int i=0;i<arr.length;i++) {
            if (arr[i] > limite) {
                result[index++] = arr[i];
            }
        }
        
        return result;
        
    }
}
    
    
