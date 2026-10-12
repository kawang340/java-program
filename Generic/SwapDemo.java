// swap elements of an array (34.23,12,2)

class Swapping{
    <t>void swap(t[] arr, int i, int j){
        t temp = arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
}
class SwapDemo{
    public static void main(String[] args){
        Swapping s = new Swapping();
        Integer[] arr = {10,20};
        System.out.println("Before swapping:");
        for(Integer x: arr){
            System.out.println(x+" ");
        }
        s.swap(arr,0,1);
        System.out.println("afterr swapping:");
        for(Integer x: arr){
            System.out.println(x+" ");
        }
    }
}