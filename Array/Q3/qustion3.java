// Reverse an array in-place without using extra space.
package Array.Q3;

import java.util.Scanner;

public class qustion3 {
    public static void ReversArry(int number[]) {

        int l = 0;
        int r = number.length - 1;
        while (l < r) {
            int temp = number[l];
            number[l] = number[r];
            number[r] = temp;
            l++;
            r--;
        }

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Size of Arry: ");
        int n = sc.nextInt();
        int[] number = new int[n];
        if (n <= 0) {
            System.out.println("Arry Should be Greter than 0");
        } else {

            System.out.print("Enter " + n + " Elements");
            for (int i = 0; i < n; i++) {
                number[i] = sc.nextInt();
            }
        }

        ReversArry(number);

        for (int i : number) {
            System.out.print(i + " ");
     
        }
        sc.close();
    }

}
