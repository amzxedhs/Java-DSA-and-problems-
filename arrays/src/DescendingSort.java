import java.util.Arrays;

public class DescendingSort {
    public static void main(String[] args) {
        int[] arr={34 ,54 ,23 ,11 ,27 ,88 ,0};
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        for(int j=arr.length-1;j>=0;j--){
            System.out.print(arr[j]+" ");
        }
    }
}
