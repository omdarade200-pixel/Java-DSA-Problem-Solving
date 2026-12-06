// Find the second largest distinct element in an array. If it doesn't exist, return -1.
package Array.Q2;

public class Q2 {
    public static void main(String[] args) {
        int []number={10,5,10,8,3};
        int larg=number[0];
        int slarg=-1;
        for(int i=0;i<number.length;i++){
            if(larg<number[i]){
                slarg=larg;
                larg=number[i];
            }
            else if(larg>number[i] && (slarg==-1||slarg<number[i])){
                slarg=number[i];
            }
            
        }
        System.out.println("Second Largest number in Array : "+slarg);
    }
}