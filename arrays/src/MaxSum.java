public class MaxSum {

    static void DisplayMatrix(int[][] matrix) {
        int sum,maxsum=0,maxsumindex=0;
        for (int i = 0; i < matrix.length; i++) {
            sum=0;
            System.out.print("The sum of the elements in the row "+ (i+1)+ " is: ");
            for (int j = 0; j < matrix[i].length; j++) {
                sum+=matrix[i][j];
            }
                    System.out.println(sum);
            if(sum>maxsum){
                maxsum=sum;
                maxsumindex=i;
            }
        }
        System.out.println("The maximum sum of the elements in the row "+ (maxsumindex+1)+" is: "+maxsum);
    }
    public static void main(String[] args) {
        int[][] matrix = {{1,2},{1,2,3,4,8,9},{1,2,3,4,5,6}};
        DisplayMatrix(matrix);

    }}
