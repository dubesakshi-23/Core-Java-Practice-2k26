//Q1.Online Payment System – Using Interface

interface Payment{
	void processPayment(double amount);
	double getCharges(double amount);
}
class UPI implements Payment{
	public void processPayment(double amount){
        double finalAmount = amount + getCharges(amount);
        System.out.println("UPI Payment: " + finalAmount);
    }

    public double getCharges(double amount){
        return 0;
    }
}
class CreditCard implements Payment{
	public void processPayment(double amount){
		double finalAmount = amount + getCharges(amount);
		System.out.println("CreditCard Payment: "+finalAmount);
	}
	public double getCharges(double amount){
        return amount * 0.02;
    }
}
class DebitCard implements Payment{
	public void processPayment(double amount){
        double finalAmount = amount + getCharges(amount);
        System.out.println("DebitCard Payment: " + finalAmount);
    }

    public double getCharges(double amount){
        return amount * 0.01;
    }
}
public class Q1PaymentSystem {
    public static void main(String[] args) {

        Payment[] p = new Payment[5];

        p[0] = new UPI();
        p[1] = new CreditCard();
        p[2] = new DebitCard();
        p[3] = new CreditCard();
        p[4] = new UPI();

        double[] amounts = {1000, 2000, 1500, 3000, 500};

        int creditCount = 0;

        for (int i = 0; i < p.length; i++) {
            p[i].processPayment(amounts[i]);

            // counting CreditCard payments
            if (p[i] instanceof CreditCard) {
                creditCount++;
            }
        }

        System.out.println("Total CreditCard Payments: " + creditCount);
    }
}