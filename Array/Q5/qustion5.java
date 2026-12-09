// Array has numbers from 1 to n with one missing. Find it.
package Array.Q5;

import java.util.Scanner;

class qustion5{
 
    public static int Expectedsum(int n){
        return n*(n+1)/2;
    }

    public static int arraysum(int[] n){
        int sum=0;
        for(int i=0;i<n.length;i++){
            sum +=n[i];
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enetr the size of Array : ");
        int size=sc.nextInt();
        System.out.print("Enetr the maximum element: ");
        int n=sc.nextInt();
        int [] number=new int[size];
           System.out.print("Enter "+size+ " Elements ");
        for(int i=0;i<size;i++){
            number[i]=sc.nextInt();
        }
          int e=Expectedsum(n);
          int a=arraysum(number);
          
        System.out.println("Missing number is : "+ (e-a));
      
        sc.close();
        
    }

}