 //Super Method and THIS()

// class A{
//     public A(){
//         super();
//         System.out.println(" im in A");
//     }
//     public A(int n){
//         super();
//         System.out.println(" im in A int");
//     }
// }
// class B extends A{
//     public B(){
//         super();
//         System.out.println(" im in B");
//     }
//     public B(int n){
//         this();
//         //super(n);
//         System.out.println(" im in B int");
//     }
// }
// public class Supmeth{
//     public static void main(String args[]){
//         B obj =new B(5);
//        // B obj=new B();
//     }
// }



class A{
    public void show(){
        System.out.println("Show a");
    }
    public void config(){
        System.out.println("Config A");
    }
}
class B extends A{
    public void show(){
        System.out.println("Show B");
    }
}
public class Supmeth{
    public static void main(String args[]){
        B obj =new B();
        obj.show();
        obj.config();
    }
}