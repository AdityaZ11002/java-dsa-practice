//enchences array

package Array_1D;

import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int a[] = new int[5];
        System.out.println("Enter the number: ");

        for (int i = 0; i <= a.length - 1; i++) {
            a[i] = scan.nextInt();
        }

        System.out.println("Element are: ");
        
        for (int x : a ) {
        	System.out.print(x + " ");
        }
        
        
        scan.close();
    }
}

