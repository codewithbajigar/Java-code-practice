
class Student{
    public static void main(String args[]){
	StudentDetails s1=new StudentDetails();
	s1.set("Manoranjan",25);
	s1.get();
	try{
		StudentDetails s2=(StudentDetails) s1.clone();
		s2.roll=29;
		s2.name="munnu";
		System.out.println("-------------After Clon ----------------");
		s1.get();
		s2.get();
	}catch(CloneNotSupportedException e){
		System.out.println(e);
	}
    }
}
class StudentDetails implements Cloneable{
	String name;
	int roll;
	public void set(String name,int  roll){
		this.name=name;	
		this.roll=roll;
	}
	public void get(){
		System.out.println("Nmme: "+ name + "  , Roll Number:"+ roll);
	}
	protected Object clone() throws CloneNotSupportedException{
	return super.clone();
	}
}

