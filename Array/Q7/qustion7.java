package Array.Q7;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class qustion7 {
    
    public static int[] TwoSum(int[]num,int target){
        HashMap<Integer,Integer> map= new HashMap<>();
        for(int i=0;i<num.length;i++){
            int comp=target-num[i];
            if(map.containsKey(comp)){
                return new int[]{map.get(comp),i};
            }
            map.put(num[i],i);
            
        }

             return null;
    }
    
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the Array size: ");
        int size=sc.nextInt();

        int[]number = new int[size];

        System.out.print("Enter the array Elements: ");
        for(int i=0;i<size;i++){
            number[i]=sc.nextInt();
        }

        System.out.print("Enter the Traget: ");
        int target=sc.nextInt();

        int[]result=TwoSum(number, target);

        if(result!=null){
            System.out.println("Indices: "+Arrays.toString(result));
        }
        else{
            System.out.println("No pair Found...");
        }
        sc.close();
    }
}
