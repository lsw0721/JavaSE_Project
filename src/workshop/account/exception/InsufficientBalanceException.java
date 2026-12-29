package workshop.account.exception;

public class InsufficientBalanceException extends Exception {
	private int currentBalance;

	public InsufficientBalanceException(String errMessage, int currentBalance) {
		//부모 클래스의 생성자를 호출
		super(errMessage);
		this.currentBalance = currentBalance;
	}
	
	public int getCurrentBalance() {
		return currentBalance;
	}
}
