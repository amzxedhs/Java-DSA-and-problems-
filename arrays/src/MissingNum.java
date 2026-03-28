public class MissingNum {
    static int missingnum(int[] arr){
        int n=arr.length;
        int sum=n*(n+1)/2;
        int yoursum=0;
        for(int i:arr){
            yoursum+=i;
        }
        return sum-yoursum;

    }
    public static void main(String[] args) {
        int[] arr={1,0,3,2};
        System.out.println(missingnum(arr));
    }
}
