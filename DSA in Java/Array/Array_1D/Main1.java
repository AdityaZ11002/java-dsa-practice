package Array_1D;

import java.util.Scanner;

public class Main1 {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int a[] = new int[5];
        System.out.println("Enter the number: ");

        for (int i = 0; i <= a.length - 1; i++) {
            a[i] = scan.nextInt();
        }

        System.out.println("Element are: ");
        System.out.print("[");

        for (int i = 0; i <= 4; i++) {
            if (i != a.length - 1) {     // or (i < a.length-1)
                System.out.print(a[i] + ",");
            } else {
                System.out.print(a[i]);
            }
        }

        System.out.print("]");
        
        
        
        scan.close();
    }
}
