import java.util.Scanner;
class SecondLar{
  public static void main(String[] args){
    Scanner s = new Scanner(System.in);
    int a[] = new int[5];
    int temp;
    System.out.println("Enter 5 numbers:");
    for(int i = 0;i<5;i++){
        a[i]=s.nextInt();
    }
    for(int i = 0;i<5;i++){
        for(int j=i+1;j<5;j++){
            if(a[i]<a[j]){
                temp = a[i];
                a[i]=a[j];
                a[j]=temp;
            }
        }
    }
    System.out.println("Second largest element is:"+a[1]);
  }
}