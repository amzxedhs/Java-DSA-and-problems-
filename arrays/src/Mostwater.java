public class Mostwater {
    public static void main(String[] args) {
        int[] height ={1,8,6,2,5,4,8,3,7};
        int lp=0,rp=height.length-1;
        int maxWater=0;
        while(lp<rp){
            int width=rp-lp;
            int hgt=Math.min(height[lp],height[rp]);
            int currentwater=width*hgt;
            if(maxWater<currentwater){
                maxWater=currentwater;
            }
            if(height[lp]<height[rp]){
                lp++;
            }
            else{
                rp--;
            }
        }
        System.out.println("The maximum water in the container : "+maxWater);
    }

}
