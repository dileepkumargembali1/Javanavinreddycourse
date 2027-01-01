import project2.*;
public class Main {
    public static void main(String[] args) {
        Livingbeings li=new Livingbeings();
        li.setName("dilee");
        li.display();
        Calculator obj1=new Calculator(5,10);
        System.out.println(obj1.add());
        Advancecalculator obj2=new Advancecalculator();
        int result=obj2.add();
        int a=obj2.multiplycation();

        System.out.println("multiplycation: "+ a + " Addition " + result);
    }
}