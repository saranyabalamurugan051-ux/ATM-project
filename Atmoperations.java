import java.util.*;

public class Atmoperations implements Atm {
	Variables var= new Variables();
	Map<Double,String> ministatement=new HashMap<>();

	@Override
	public void available_balance() {
		System.out.println("Available balance is: " + var.getBalance());
	}

	@Override
	public void withdraw(double withdrawAmount) {
		
		if(withdrawAmount<=var.getBalance()) {
			ministatement.put(withdrawAmount, "amount withdrawn");
			System.out.println("Collect your cash "+ withdrawAmount);
			var.setBalance(var.getBalance()-withdrawAmount);
		}
		else
			System.out.println("Insufficient balance");
		
		available_balance();
		
	}

	@Override
	public void deposit(double depositAmount) {
		ministatement.put(depositAmount, "amount deposited");
		System.out.println(depositAmount + " is deposited");
		var.setBalance(var.getBalance()+depositAmount);
		available_balance();
		
	}

	@Override
	public void ministatement() {
		for(Map.Entry<Double, String> m : ministatement.entrySet()) {
			System.out.println(m.getKey()+" "+m.getValue());
		}
		
	}

	
}
