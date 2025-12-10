public class ClassMain {
    public static void main(String[] args) {
        //OBJECT
              //object name    constructor
        SmartPhone phone1=new SmartPhone();
        phone1.make="apple";
        phone1.modelName="I phone 11";
        phone1.price=40000;
        System.out.println(phone1.make);
        System.out.println(phone1.modelName);
        System.out.println(phone1.price);

        SmartPhone phone2=new SmartPhone();
        phone2.make="samsung";
        phone2.modelName="Galaxy";
        phone2.price=30000;
        System.out.println(phone2.make);
        System.out.println(phone2.modelName);
        System.out.println(phone2.price);
        phone1.call();
        phone2.call();
        SmartPhone.message();
        
    }

    
}
