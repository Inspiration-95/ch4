public class e1{
    public static void main(String[] args){
        American("Tuesday", 16, "Sept" , 2025);
        European("Tuesday", 16, "Sept" , 2025);
    }
    
    public static void American(String w, int d, String m, int y){
        System.out.println(w+", "+m+" "+d+", "+y); 
    }
    
    public static void European(String w, int d, String m, int y){
        System.out.println(w+" "+d+" "+m+" "+y); 
    }
}