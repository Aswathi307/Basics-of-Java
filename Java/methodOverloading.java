public class methodOverloading {
       //parameter cannot be same
    static int findSum(int a,int b){
        return a+b;
    }
    static int findSum(int x,int y,int z){
        return x+y+z;
    }
    static double findSum(double c ,double d){
        return c+d;
    }
    public static void main(String[] args) {
         
        int sum1=findSum(12, 012);
        int sum2=findSum(23,12,11);
        double sum3=findSum(3.465, 4.246);
        System.out.println(sum1);
        System.out.println(sum2);
        System.out.println(sum3);
    }
    
}
