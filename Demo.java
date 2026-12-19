
// class Calculator{
// 	public int add(){
// 	    System.out.println("45");
// 	    return 0;
// 	}
// }

// class Computer{
//     public void playMusic(){
//         System.out.println("Playing music");
//     }
//     public String getPen(int cost){
//         if(cost>100){
//             return "Pen";
//         }
//         return "nothing";
//     }
// }
//METHOD OVERLOADING 
class Calculator{int num=5;
    public int add(int a,int b){
        return a+b;
    }
    public int add(int a,int b,int c){
        return a+b+c;
    }
}
public class Demo{
	public static void main(String args[]){
		// Calculator calc=new Calculator();
		// calc.add();
		// Computer comp=new Computer();
		// comp.playMusic();
		// String s=comp.getPen(10);
        // System.out.print(s);
Calculator calc=new Calculator();
Calculator calci=new Calculator();
int res=calc.add(10,12);
int result =calc.add(10,12,34);
calc.num=8;
System.out.println(calc.num);
System.out.println(calci.num);
System.out.println(res);
System.out.println(result);
	}
}