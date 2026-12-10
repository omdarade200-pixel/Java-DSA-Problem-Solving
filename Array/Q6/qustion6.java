package Array.Q6;

import java.util.Scanner;

public class qustion6 {
    
    public static void ZeroArray(int[] number ){
       int index=0;
       for (int i=0;i<number.length;i++){
           if(number[i]!=0){
              number[index]=number[i];
               index++;
           }    
       }
        for(int j=index;j<number.length;j++){
              number[j]=0;
        } 
        
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the Array: ");
        int size= sc.nextInt();
        int[]num=new int[size];
        System.out.print("Enetr "+size+" Elements");
        for(int i=0;i<num.length;i++){
            num[i]=sc.nextInt();
        }
       sc.close();
       
       


    }
}
