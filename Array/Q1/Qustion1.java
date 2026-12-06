package Array.Q1;
// Given an array of integers, find and return the largest element.
class Q1{

    public static void main(String[] args) {
        int[] number ={3,1,7,2,9,4};
        int max=number[0];
        for(int i=0;i<number.length;i++){
           if(max<number[i]){
             max=number[i];
           }   
              
    }
    System.out.println("Largest number is Array: "+max);

}
}