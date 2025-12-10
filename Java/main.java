public class main {
    /*we are creating a method .it is similar to function.
    why we are using static ?
     *static - static is a method of class main not an object of class main
     Parameters means - variable inside the method
     */
                           //parameters
    static void PrintMessage(String name){
    
        System.out.println("hello "+name);

    }
    //This is the main method
    public static void main(String[] args) {
    
             //passed the Argument
        PrintMessage("Aswathi");
        PrintMessage("smith");
        
        
    }
}
