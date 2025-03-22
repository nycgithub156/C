import java.util.Scanner;

public class MainOrdenacao {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        int[] array = new int[30];
		int op;

		for (int i = 0; i < 30; i++) {
			array[i] = randomNumber();
		}

		System.out.println("(1) - Crescent");
		System.out.println("(2) - Decrescent");

		op = scan.nextInt();

        switch(op){
            case 1:
            printArray(array, op);
            break;
            case 2:
            printArray(array, op);
            break;
        }

        scan.close();
    }

    public static int randomNumber(){
        return (int) (Math.random() * 301);
    }

    public static void bubbleSortCresc(int[] arr) {
        int n = arr.length;
        
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void bubbleSortDecresc(int[] arr) {
        int n = arr.length;
        
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] < arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void printArray(int[] arr, int option){
        System.out.println("Disordered Array:");
            
            System.out.print("[");
            
            for(int i = 0; i < 30; i++) {
                System.out.print(arr[i] +",");
            }
            
            System.out.println("]");
            
            if (option == 1) {
                bubbleSortCresc(arr);
            } else if (option == 2){
                bubbleSortDecresc(arr);
            }
            
            System.out.println("Ordered array:");
            
            System.out.print("[");
            
            for(int i = 0; i < 30; i++){
                System.out.print(arr[i] +",");
            }
            
            System.out.print("]");
    }
}
