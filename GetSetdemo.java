class GetSet{
    private String name;// we can't access this String name form GetSetdemo to access this 

   void setName(String name){// use setName method to set name cuz inside the class GetSet private variable is accessable
       this.name= name;
    }
   String getName(){
        return name;
    }
}
class GetSetdemo{
    public static void main(String[] args){
        GetSet gs = new GetSet();
        gs.setName("ryan");
        System.out.println(gs.getName());
    }
}
// hope you  understand