// thread by implementing runable interface

class A implements Runnable{
    public void run(){
       for(int i = 1;i<=5;i++){
        System.out.println("my child thread");
       }  
    }
}
class threadbyimp{
    public static void main(String[] args){
        A r = new A();
        Thread t = new Thread(r);
        t.start();
        
        for(int i = 1;i<=5;i++){
        System.out.println("my main thread");
       }  
    }
}