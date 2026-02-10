import java.util.Scanner;

class MainApp {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		ExpenseManager manager = new ExpenseManager();

		while(true){
			System.out.println("\n 1. Add Expense");

			System.out.println("2. View Expenses");

			System.out.println("3. Show Total Expense");

			System.out.println("4. Exit");
			System.out.println("Enter Choice: ");

			int ch = sc.nextInt();

			switch(ch){

			case 1:
				System.out.println("Enter Category: ");
				String cat = sc.next();

				System.out.println("Enter amount: ");
				double amt = sc.nextDouble();

				manager.addExpense(cat, amt);
				break;

			case 2:
				manager.viewExpenses();
				break;
			case 3:
				manager.totalExpense();
				break;
			case 4:
				System.exit(0);	
			}
		}
	}
}