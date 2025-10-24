package atm;

import java.util.HashMap;
import java.util.Map;

public class AtmOperationImpl  implements AtmOperationInterf{
      Atm atm= new Atm();
      Map<Double, String> ministat = new HashMap();
	
	@Override
	public void viewBalance() {
		System.out.println("Available Balance is:"+atm.getBalance());
		
	}

	@Override
	public void withdraeAmount(double withdrawAmount) {
		if(withdrawAmount % 500 == 0) {
		if(withdrawAmount <= atm.getBalance()) {
			ministat.put(withdrawAmount, "Amount Withdraw");
			System.out.println("Collect the cash"+withdrawAmount);
			atm.setBalance(atm.getBalance()-withdrawAmount);
			viewBalance();
		}else {
			System.out.println("InSufficient Balance..");
		}
			
		}
		else {
			System.out.println("Please Enterd multiple 500");
		}
	}

	@Override
	public void depositeAmount(double depositeAmount) {
		ministat.put(depositeAmount, "Amount Deposited");
	        System.out.println(depositeAmount+ "Deposited Sucessfully !!");
	        atm.setBalance(atm.getBalance() +depositeAmount);
	        viewBalance();
		
	}

	@Override
	public void viewMiniStatement() {
		for(Map.Entry<Double, String> m:ministat.entrySet()) {
			System.out.println(m.getKey()+ "" +m.getValue());
		}
		
	}

}
