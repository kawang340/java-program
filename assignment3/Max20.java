class Max{// maximum number from three qn no 20
    <t extends Comparable<t>> t findmax(t a, t b,t c){
        t max = a;
        if(b.compareTo(max)>0){
            max = b;
        }else if(c.compareTo(max)>0){
            max = c;
        }
        return max;
    }
}
class Max20{
    public static void main(String[] args){
        Max m = new Max();
       System.out.println("maximum number is:" +m.findmax(5,2,6));

    }
}