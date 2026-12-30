package chapter5.oop.good;
/* 평사원 클래스 */
public class MereClerk extends Employee {
    
    public MereClerk (String name, double salary) {
//        this.name = name;
//        this.salary = salary;
    	super(name, salary);
    }
    
    @Override //컴파일 타임에, 생기는 오류를 방지하기 위해
    public void manageSalary(double rate) {
        salary = salary+ salary*(rate/100);
    }
}
