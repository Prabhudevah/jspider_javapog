class Sample1{

    void area(){
        final double pi=3.142;
        int r=8;
        double res=pi*r*r;
        System.out.println(res);
    }
}
public class Pog1 {
    public static void main(String[] args) {
        Sample1 s=new Sample1();
        s.area();
    }
    
}
