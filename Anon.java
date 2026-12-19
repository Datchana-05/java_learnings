class A{
    public A(){
        System.out.println("object created");
    }
    public void show(){
        System.out.println("iam in A");
    }
}
public class Anon{
    public static void main(String args[]){
        
        new A();
        System.out.println("Object ID hi: " + System.identityHashCode(new A()));  
        new A().show();    
        System.out.println("Object ID: " + System.identityHashCode(new A()));   
        new A();  
        System.out.println("Object ID: " + System.identityHashCode(new A()));          
    }
}