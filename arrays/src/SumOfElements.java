public class SumOfElements {
    public static void main(String[] args) {
        int[] num ={10,13,9,14,15};
        int sum=0;
        for(int i:num){
            sum+=i;
        }
        System.out.println("The sum of the numbers in the array is : "+sum);
    }
}
