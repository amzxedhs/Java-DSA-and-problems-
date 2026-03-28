import java.util.Arrays;

public class InplaceRev {
    static int[] reversed(int[] arr){
        int right=arr.length-1,temp;
        for(int i=0;i<arr.length/2;i++){
            temp = arr[i];
            arr[i]=arr[right];
            arr[right]=temp;
            right--;
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] myarr ={2,5,3,1,6};
        System.out.println(Arrays.toString(reversed(myarr)));
    }
}
