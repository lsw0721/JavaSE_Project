package chapter5.oop.good;

/*
 * 임플로이가 추상 클래스일때
 * Employee emp = new Employee(x)
 * Employee emp = new Manager(O)
 * */

public abstract class Employee {

	private String name;
	protected double salary;

	public Employee() {
		super();
	}

	public Employee(String name, double salary) {
		super();
		this.name = name;
		this.salary = salary;
	}

	public String getName() {
		return this.name;
	}

	public double getSalary() {
		return this.salary;
	}
	
	public abstract void manageSalary(double rate);
}