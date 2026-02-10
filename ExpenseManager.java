import java.util.ArrayList;

class ExpenseManager {
	ArrayList<Expense> expenses =new ArrayList<>();

	void addExpense(String category, double amount){
		expenses.add(new Expense(category,amount));
		System.out.println("Expense Added Successfully ");
	}

	void viewExpenses(){
		if (expenses.isEmpty()){
			System.out.println("No expenses recorded ");
			return;
		}
		for (Expense e : expenses){
			e.display();
		}
	}
	void totalExpense(){
		double total = 0;
		for (Expense e : expenses){
			total += e.amount;
		}
		System.out.println("Total Expense : " + total);
	} 
}