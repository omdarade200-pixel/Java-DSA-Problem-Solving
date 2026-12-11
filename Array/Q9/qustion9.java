package Array.Q9;

import java.util.Scanner;

public class qustion9 {
    
    public static int[] productOfArray(int[]num ){
        int n=num.length;
        int result[]= new int[n];

        int left=1;
        for(int i=0;i<n;i++){
            result[i]=left;
            left=left*num[i];
        }

        int right =1;
        for(int i=n-1;i>=0;i--){
            result[i]=result[i]*right;
            right=right*num[i];
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enetr the size of the Array: ");
        int size=sc.nextInt();
       // if(size<0){
        //    System.out.println("Size shuld be greter than zero");
        //}
       
         int[]arr=new int[size];
            System.out.print("Enter the Elements of the Array : ");
            for(int i=0;i<arr.length;i++){
                arr[i]=sc.nextInt();
            }

        int[] resul=productOfArray(arr);

        System.out.print("Product of the Array Expect Self: ");
        for(int i=0;i<resul.length;i++){
            System.out.print(resul[i]+" ");
        }
        sc.close();
    }
}
