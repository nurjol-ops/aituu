import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int[] arr = new int[a];

        for(int i = 0; i < a; i++){
            arr[i] = scanner.nextInt();
        }
        for(int i = 0; i < a; i++){
            for(int j = i + 1; j < a; j++){
                if(arr[i] > arr[j]){
                    int fv = arr[i];
                    arr[i] = arr[j];
                    arr[j] = fv;
                }
            }
            System.out.println(arr[i]);
        }
    }
}