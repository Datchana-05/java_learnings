// class Human{
//     private int age;
//     String name="Reena";
//     //to access priavte variable we use getter and setter methods
//     public int getAge(){
//         return age;
//     }
//     // public void setAge(int a){
//     //     age=a;
//     // }
//     // public void setAge(int age,Human obj){
//     //     Human obj1=new Human();
//     //     obj1.age=age;
//     //    // this.age=age;
//     // }
//     public void setAge(int age){
//         this.age=age;
//     }
// }



// class Student{
//     int rollno;
//     String name;
// }
// public class Arrobj{
//     public static void main(String a[]){
//         Student s1=new Student();
//         s1.rollno=1;
//         s1.name="Ajay";
//         Student s2=new Student();
//         s2.rollno=2;
//         s2.name="Bob";
    
//         //int arr =new int[2];
//         // Student s[] =new Student[2];//array of objects
//         // s[0]=s1;
//         // s[1]=s2;
//         // // for(int i=0;i<s.length;i++){
//         // //     System.out.println(s[i].rollno+" "+s[i].name);
//         // // }

//         // //enhance for loop
//         // for(Student st:s){
//         //     System.out.println(st.rollno+" "+st.name);
//         // }


//         // //strings in java
//         // String name =  new String("Alice");
//         // //or
//         // //String n="Arjun";
//         // System.out.println(name.charAt(1));
//         // System.out.println(name.length());
//         // System.out.println(name.concat(" Rio"));


//         //Mutable and Immutable Strings
//         // String s4="Navin";
//         // s4=s4+" Kumar";
//         // System.out.println(s4);
//         //System.out.println(s1==s2);//true

//         // StringBuffer sb =new StringBuffer("Anci");
//         // System.out.println(sb.length());
//         // System.out.println(sb.append(" Smith"));
//         // String sb1=sb.toString();
//         // System.out.println(sb1);
//         // sb.deleteCharAt(3);
//         // sb.insert(3,"o");
//         // System.out.println(sb);



//         //encapsulation
//         Human obj=new Human();
//         // obj.age=20;
//         // obj.name="bribe";
//         // System.out.println(obj.age+" "+obj.name);
//         //System.out.println(obj.getAge());

//         // obj.setAge(20,obj);
//         obj.setAge(30);

//         System.out.println("hi "+obj.getAge());


//     }
// }


//constructor
class Human{
    private int age;
    String name;

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public Human(int a,String name){
        this.age=a;
        this.name=name;
    }
}
public class Arrobj{
    public static void main(String args[]){
       // Human obj=new Human();         ///default constructor
        Human obj1=new Human(10,"Navin"); //parameterized constructor
        // System.out.println(obj.getName());
        // System.out.println(obj.getAge());
        System.out.println(obj1.getName());
        System.out.println(obj1.getAge());
    }
}