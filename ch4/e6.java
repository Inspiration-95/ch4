
import java.lang.Math;

public class e6{
    public static void main(String[] args){
        System.out.println(ma(1,2,3));
        System.out.println(ma(0.5,Math.cos(Math.PI/4),Math.sin(Math.PI/4)));
        System.out.println(ma(1,Math.log10(10),Math.log10(20)));
    }
    
    public static double ma(double x, double y, double z){
        return x*y+z;
    }
    
    public static double es(double i){
        return ma(i,Math.exp(-1*i),Math.sqrt(1-Math.exp(-1*i)));
    }
}