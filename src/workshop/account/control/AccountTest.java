package workshop.account.control;


import workshop.account.entity.Account;	
import workshop.account.exception.InsufficientBalanceException;

public class AccountTest {
	public static void main(String[] args) {
		Account account = new Account();
		
		account.setCustId("A1100");
        account.setAcctId("221-22-3477");
        account.deposit(100000);
       

        System.out.println("고객번호 : " + account.getCustId());
        System.out.println("계좌번호 : " + account.getAcctId());
        System.out.println("잔액 : " + account.getBalance());
        
        //toString() 메서드 호출하기
        //workshop.account.entity.Account@2a139a55
        //부모 클래스 Object의 toString()	메서드가 호출 된 것임.
        
        //Account [custId=A1100, acctId=221-22-3477, balance=100000]
        //Account의 toString() 메서드가 호출된 것임.
        
        System.out.println(account);

        try {
            account.deposit(10000);
            System.out.println("잔액 : " + account.getBalance());

            account.withdraw(20000);
            System.out.println("잔액 : " + account.getBalance());

            account.withdraw(100000);
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage() + e.getCurrentBalance());
        }
	}
}
