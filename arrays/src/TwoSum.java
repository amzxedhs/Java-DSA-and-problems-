import java.util.Arrays;

public class TwoSum {
    static void twosum(int[]arr,int num){
        int[] result = new int[0];
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(num==arr[i]+arr[j]){
                    result=new int[]{i,j};
                        System.out.println(Arrays.toString(result));
                    return;
                }
            }
            
        }
    }
    public static void main(String[] args) {
        int[] Myarr ={1,2,6,7,4};
        int target=5;
        twosum(Myarr,target);
    }
}
