public class array {
    public static void main(String[] args) {
        String fruits[]={"banana","apple","orange","grapes"};
        int numbers[]={10,364,47,2638,546};
        System.out.println(fruits[0]);
        System.out.println(numbers[3]);
        System.out.println(numbers[1]+numbers[3]);
        System.out.println(fruits[3]);
        fruits[3]="Melon";
        System.out.println(fruits[3]);
        System.out.println(fruits.length);
        System.out.println("elements in the array");
        for(int i=0;i<fruits.length;i++){
              System.out.println(fruits[i]);

        //Two dimentional array
        int arr[][]={{23,1,43,21},{43,21,12,11}};            //           0     1     2    3     
        System.out.println(arr[0][3]);
        System.out.println("Addition of two array");       //      0    23    1    43    21 
        System.out.println(arr[0][1]+arr[1][2]);                  
        }                                                    //      1    43    21   12    11

    }
}
