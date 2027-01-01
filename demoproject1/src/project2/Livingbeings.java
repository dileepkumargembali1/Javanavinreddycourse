package project2;

public class Livingbeings {
      protected String name;
    public Livingbeings() {
        System.out.println("Livingbeings constructor");
    }

    public void display(){

        System.out.print("Living beings :");
        System.out.println(name);
    }

    public void setName(String name){
        if (name=="dileep")
        {
        this.name =name;
        }
        else{
            this.name =null;
        }
    }


}
