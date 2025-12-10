public class show {
    //we need to create object in main class
    public static void main(String[] args) {
        teachers t1=new teachers();
        t1.name="alen";
        t1.number=2334;
        t1.showAddress();

        students st1=new students();
        st1.name="aswin";
        st1.number=23476;
        st1.showAddress();

        staffs s1=new staffs();
        s1.name="john";
        s1.number=8765;
        s1.showAddress();
    }
    
}
