class Confused{
    public static void main(String[] args){
        for(int i=0;i<10;i++){
            try{
            System.out.println(i);
            Thread.sleep(1000);/* it's like checked exception we must tell what if here occures an exception 
            so we use try and catch even if it will not occcure exception reallife example seat bealt of car*/
            }
            catch(InterruptedException e){
                System.out.println("thread was interrupted");
            }
        }
    }
}// ok now i think i know  how it works 