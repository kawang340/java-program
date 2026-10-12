// isAlive()

class  A extends Thread{
    public void run(){
        System.out.println("isAllive method program..!");
    }
}
class isAliveDemo{
    public static void main(String[] args){
        A t1 = new A();
        A t2 = new A();
        
        System.out.println(t1.isAlive());// first false
        t1.start();
         System.out.println(t1.isAlive());// second true
        t2.start();
    }
}