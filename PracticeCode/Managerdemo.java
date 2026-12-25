public class Managerdemo{
	public static void main(String a[]){
	B obj =new B("Manoranjan kumar",100000.0000,"Student");
	obj.get();

	}
}
 class  A{
	String name;
	double salary;
	A(String n,double s){
		name=n;
		salary=s;
	}
	public void get(){
		System.out.println("Name----->" +name+"   \nSalary----->$ "+salary);
	}
}
class B extends A{
	String post;
	B(String n,double s,String p){
		super(n,s);
		post=p;
	}

	public void get(){
		super.get();
		System.out.println("Post----->"+post);
	}

}
