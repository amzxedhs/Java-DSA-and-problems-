public class CountNum {
    public static void main(String[] args) {
        int[] num={1,2,3,1,4,5,1,6,7};
        int count=0;
            for(int i:num){
                if(i==1){
                count++;}
        }
            System.out.println("The number of times 1 appears in the array is :" +count);
    }
}
