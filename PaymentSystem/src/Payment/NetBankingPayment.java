package Payment;

public class NetBankingPayment extends Pay {
	@Override
	public void pay(double amount) {
		System.out.println("Net banking Payment Successfully");
		System.out.println("Amount Paid: "+amount);
	}

}
