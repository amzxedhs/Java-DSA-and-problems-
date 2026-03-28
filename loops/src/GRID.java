public class GRID {
    public static void main(String[] args) {
        for(int i=3;i>0;i--){
            for(int j=3;j>=i;j--){
                System.out.print("("+i+","+j+")");
            }
            System.out.println();
        }
    }
}
