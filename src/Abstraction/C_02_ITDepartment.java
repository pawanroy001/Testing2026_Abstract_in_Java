package Abstraction;

public abstract class C_02_ITDepartment implements C_01_Employee {
	
	public abstract void dept();
	
	public abstract void salary();
	
	@Override
	public void Setup() {
		System.out.println("Setup: Dell Desktop Setup and Additional monaday");
	}
	@Override
	public void support() {
		System.out.println("support: ReliSource IT,HelpDesk");
	}
	
	

}
