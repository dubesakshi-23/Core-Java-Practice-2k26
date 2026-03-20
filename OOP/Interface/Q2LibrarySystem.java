//Q2. Library Fine Calculation – Interface with Rules

interface FineCalculator{
	double calculateFine(int daysLate);
}
class Book implements FineCalculator{
	public double calculateFine(int daysLate){
		return 2 * daysLate;
	}
}
class Magazine implements FineCalculator{
	public double calculateFine(int daysLate){
		return 3 * daysLate;
	}
}
class ResearchPaper implements FineCalculator{
	public double calculateFine(int daysLate) {
        double fine = daysLate * 5;

        if (daysLate > 10) {
            fine += 50;
        }

        return fine;
    }
}
public class Q2LibrarySystem {
    public static void main(String[] args) {

        FineCalculator[] items = new FineCalculator[8];

        items[0] = new Book();
        items[1] = new Magazine();
        items[2] = new ResearchPaper();
        items[3] = new Book();
        items[4] = new Magazine();
        items[5] = new ResearchPaper();
        items[6] = new Book();
        items[7] = new Magazine();

        int[] daysLate = {5, 12, 8, 15, 3, 20, 7, 11};

        double totalFine = 0;

        for (int i = 0; i < items.length; i++) {
            double fine = items[i].calculateFine(daysLate[i]);

            System.out.println("Item " + (i + 1) + " | Days Late: " + daysLate[i] + " | Fine: Rs." + fine);

            totalFine += fine;
        }

        System.out.println("Total Fine Collected: Rs." + totalFine);
    }
}