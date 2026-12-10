package Array.Q8;

import java.util.Scanner;

public class qustion8 {
    public static void ProfitCal(int[] num ){
        int minPrice=num[0];
        int Maxpro=0;
        int buyPrice=num[0];
        int sellPrice=num[0];

        for(int i=0;i<num.length;i++){
        if (num[i] < minPrice) {
                minPrice = num[i];
                buyPrice=num[i];
            }
        int profit=num[i]-minPrice;
        
        if(profit>Maxpro){
           Maxpro=profit;
           sellPrice=num[i];
        }

            
        }

     System.out.println("Output : "+Maxpro+"(buy at "+buyPrice+", sell at "+sellPrice+")");
    }

    public static void main(String[] args) {
    
        Scanner sc = new Scanner(System.in);
        System.out.print("Enetr the size of Array: ");
        int size=sc.nextInt();

        int[] number=new int[size];
        System.out.print("Enter the Array Elements : ");
        for(int i=0;i<number.length;i++){
            number[i]=sc.nextInt();
        }

        ProfitCal(number);
        
    }
}

