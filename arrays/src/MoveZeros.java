import java.util.Arrays;

public class MoveZeros {
    static void movezeros(int[] arr){
        int i=0;
            for(int j=0;j<arr.length;j++){
                if(arr[j]!=0){
                    int temp =arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                    i++;
                }
            }
        System.out.println(Arrays.toString(arr));
        }
    public static void main(String[] args) {
        int[] myarr ={1,0,3,0,5,0,7};
        movezeros(myarr);
    }
}
