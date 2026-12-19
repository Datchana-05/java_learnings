class Mobile{
    String brand; 
    // static String brandstatic variable is shared by all objects of the class
    int price;
    static String name;
    // public void show(){
    //     System.out.println(brand+" "+price+" "+name);
    // }
    public static void show(Mobile obj){//static method can be called without creating object
        System.out.println(obj.brand+" "+obj.price);
    }

    //constructor
    public Mobile(){
        brand="samsung";
        price=100000;
        name="Galaxy";
        System.out.println("iam in constructor");
    }

    //static block
    static{
        name="Phone";
        System.out.println("iam in static block");
    }
}


public class Constatic{
    public static void main(String args[]) throws ClassNotFoundException{
        // Mobile m1=new Mobile();
        // m1.brand="Samsung";
        // m1.price=20000;
        // m1.name="Galaxy";
        // Mobile m2=new Mobile();
        // m2.brand="Apple";
        // m2.price=80000;
        // m2.name="Iphone";
        // //Mobile.name="Iphone 14";
        // // m1.show();
        // // m2.show();
        // //Mobile.show();
        // Mobile.show(m1);
        // Mobile.show(m2);

        // Mobile obj1=new Mobile();
        // obj1.brand="appes";
        // obj1.price=10003;
        // obj1.name="Iphone 54";

        //without creating object we can call static method
        Class.forName("Mobile");
    }
}