package Abstraction;

public class C_03_HRDepartment extends C_02_ITDepartment  {

	@Override
	public void dept() {
		// TODO Auto-generated method stub
		System.out.println("Dept: Engineering,IT");
		
	}

	@Override
	public void salary() {
		// TODO Auto-generated method stub
		System.out.println("Salary: This is a Salary Block");
	}
	
	public void bonus() {
		System.out.println("Bonus: This is a bonus Block");
	}
	
	public static void main(String[] args) {
		C_03_HRDepartment obj1 = new C_03_HRDepartment();
		obj1.dept();
		obj1.salary();
		obj1.Setup();
		obj1.support();
		obj1.bonus();
		
		System.out.println("===============================");
		C_02_ITDepartment obj2 = new C_03_HRDepartment();
		obj2.dept();
		obj2.salary();
		obj2.salary();
		obj2.Setup();
		obj2.support();
		
		
		
	}
	
	

}
