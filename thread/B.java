class A extends Thread{
   
    public void run(){
        
        try{
        for(int i=1;i<=5;i++){
            System.out.println("ryan");
            Thread.sleep(1000);
        }
        }
        catch(InterruptedException e){

        }
    }
}
class B{
    public static void main(String[] args)throws InterruptedException{
     A t = new A();
     t.start();
     for(int i=1;i<=5;i++){
            System.out.println("mr");
            Thread.sleep(1000);
        }

    }
}