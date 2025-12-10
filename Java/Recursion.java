public class Recursion {
    static int sum(int a){
        /*when we are using recursion we need to use condition statement (if)
        Otherwise it will be infinity.we will get error.It act like a loop*/
       if (a>0){
         return a+sum(a-1);
       }
       else{
        return 0;
       }

    }
    public static void main(String[] args) {
        int result=sum(5);
        System.out.println(result);
        
    }
    
}
