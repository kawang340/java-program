import java.util.Scanner;//finding max element of each row
class MaxElement{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int[][]n = new int[3][3];
        int i,j;
        
        for(i=0;i<3;i++){
            for(j=0;j<3;j++){
                n[i][j]=s.nextInt();
            }
        }
        for(i=0;i<3;i++){
            int max = n[i][0];
            for(j=0;j<3;j++){
                if(n[i][j]>max)
                 max = n[i][j];
            }
            System.out.println(" max elements");
             System.out.println(max);
        }
       


    }
}