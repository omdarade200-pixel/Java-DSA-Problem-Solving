// Rotate array to the right by k steps.
package Array.Q4;

import java.util.Scanner;

public class qustion4 {
    public static void RotateArray(int[] number,int k){
        int n=k;
        for(int j=0;j<n;j++){
            int temp=number[number.length-1];
            for(int i=number.length-1;i>0;i--){
                number[i]=number[i-1];
            }
            number[0]=temp;
        }
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the size of the Array: ");
        int s=sc.nextInt();
        System.out.print("Enter the Rotation : ");
        int r=sc.nextInt();
        if(s<0){
            System.out.println("Array should not be Zero");
        }
        int[]num=new int[s];
        System.out.print("Enter "+s+ " Elements ");
        for(int i=0;i<s;i++){
            num[i]=sc.nextInt();
        }

        RotateArray(num,r);
        
        for (int i : num) {
            System.out.print(i +" ");
        }
        sc.close();
    }
}
