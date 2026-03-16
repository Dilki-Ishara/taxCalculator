import java.util.*;
class taxCalculator {
	
	static Scanner input = new Scanner (System.in);
	
	public static void invalidMsg(){
		System.out.println("\tInvalid input... Enter correct option.\n");
	}
	
	public static void hasNext(){
		System.out.println("\tInvalid input... Enter numeric values only.");
        input.nextLine();
        System.out.print("\t\tPress Enter to continue...");
		input.nextLine();
		cleanConsole();
	}
	
	public static void exit(){
		System.out.println("Exiting program. Goodbye!");
        System.exit(0);
	}
	
	public static int backExit() {
		
		while (true) {
                System.out.println("\n\t\t[01] Back to previous menu");
                System.out.println("\t\t[02] Exit\n");
                System.out.print("\tEnter your choice: ");

                if (!input.hasNextInt()) {
                    hasNext();
                    continue;
                }

                int choice = input.nextInt();
                
                if (choice == 1) return 1; // back to previous Menu
                else if (choice == 2) {
                    exit();
                } else {
                    invalidMsg();
                }		
        }
	}
	
	public static void cleanConsole(){
		// Clear console (optional)
        try {
			final String os = System.getProperty("os.name");
			if (os.contains("Windows")) {
				new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
			} else {
				System.out.print("\033[H\033[2J");
				System.out.flush();
				}
			} catch (final Exception e) {
			e.printStackTrace();
			// Handle any exceptions.
			}
	}
	
	public static int enterOption(){
		while(true){

        System.out.print("Enter an Option to Continue --> ");

        if(!input.hasNextInt()){
            System.out.println("\n\tInvalid Input... Enter numeric values only.\n");
            input.next(); // remove wrong input
            continue;
        }
        int option4 = input.nextInt();
		input.nextLine();
		return option4;
		}
	}
	
	public static void rentTax() {

    L2: do{ // Outer loop for repeating the Rent Tax calculation

        cleanConsole();

        System.out.println("+--------------------------------------------------------------+");
        System.out.println("|                          RENT TAX                            |");
        System.out.println("+--------------------------------------------------------------+ \n");

        double payment = 0;

        // Input validation loop
        L3: while (true) {

            System.out.print("Enter Rent Payment Amount : ");

            // Check if input is a valid double
            if (!input.hasNextDouble()) {
                hasNext();
                continue L2;  // prompt again
            }

            payment = input.nextDouble();

            if (payment > 0) {
                break; // valid number
            } else {
                System.out.println("\tInvalid input... Enter a value greater than 0.");
                continue L3;
            }
        }

        // Tax calculation
        if (payment <= 100000) {
            System.out.println("\nYou don't have to pay Rent Tax...");
        } else {
            double tax = (payment - 100000) * 0.10;
            System.out.println("\nRent Tax to pay : Rs." + tax);
        }

        // Yes/No loop to ask user if they want to calculate again
        L4: while (true) {

            System.out.print("\nDo you want to calculate Rent Tax again (Yes/No) : ");
            String choice = input.next().trim().toLowerCase();

            if (choice.equals("yes")) {
                break; // repeat calculation
                
            } else if (choice.equals("no")) {
				int action = backExit(); 
				if (action == 1) return;
                
            } else {
                invalidMsg();
                continue L4;     // ask again
            }
        }
	}while(true);
	}
	
	public static void bankInterestTax(){
		
		L2:do{ // Outer loop for repeating the Rent Tax calculation

        cleanConsole();

        System.out.println("+--------------------------------------------------------------+");
        System.out.println("|                     BANK INTEREST TAX                        |");
        System.out.println("+--------------------------------------------------------------+ \n");
        
        double interest = 0;

        // Input validation
        while(true){

            System.out.print("Enter Annual Bank Interest Amount : ");

            if(!input.hasNextDouble()){
                hasNext();
                continue L2;
            }

            interest = input.nextDouble();

            if(interest > 0){
                break;
            }else{
                System.out.println("\tInvalid input... Enter value greater than 0.");
            }
        }

        // Tax calculation
        double tax = interest * 0.05;

        System.out.println("\nBank Interest Tax to pay : Rs." + tax);

        // Repeat or Back
        L4:while(true){

            System.out.print("\nDo you want to calculate Bank Interest Tax again (Yes/No) : ");
            String choice = input.next().trim().toLowerCase();

            if(choice.equals("yes")){
                break; // repeat calculation
            }
            else if(choice.equals("no")){
                int action = backExit(); 
				if (action == 1) return;
            }
            else{
                invalidMsg();
                continue L4;
            }
        }
		}while(true);
	}
	
	public static void dividendTax(){
		
		L2:do{ 

        cleanConsole();

        System.out.println("+--------------------------------------------------------------+");
        System.out.println("|                       DIVIDENT TAX                           |");
        System.out.println("+--------------------------------------------------------------+ \n");
        
        double dividend = 0;

        // Input validation
        L3:while(true){

            System.out.print("Enter Dividend Amount : ");

            if(!input.hasNextDouble()){
                hasNext();
                continue L2;
            }

            dividend = input.nextDouble();

            if(dividend > 0){
                break;
            }else{
                System.out.println("\tInvalid input... Enter value greater than 0.");
                continue L3;
            }
        }

        // Tax calculation
        if(dividend <= 100000){
            System.out.println("\nYou do not have to pay Dividend Tax....");
        }else{
            double tax = (dividend - 100000) * 0.14;
            System.out.println("\nDividend Tax to pay : Rs." + tax);
        }

        // Repeat or Back
        L4:while(true){

            System.out.print("\nDo you want to calculate Dividend Tax again (Yes/No) : ");
            String choice = input.next().trim().toLowerCase();

            if(choice.equals("yes")){
                break; // repeat calculation
            }
            else if(choice.equals("no")){
                int action = backExit(); 
				if (action == 1) return;
            }
            else{
                invalidMsg();
                continue L4;
            }
			}
		}while(true);
	}
	
	
	public static void withholdingTax(){
		
		cleanConsole();
		
		System.out.println("+--------------------------------------------------------------+");
		System.out.println("|                      WITHHOLDING TAX                         |");
		System.out.println("+--------------------------------------------------------------+ \n");
		
		System.out.println("\t\t[01] Rent Tax \n");
		System.out.println("\t\t[02] Bank Interest Tax \n");
		System.out.println("\t\t[03] Dividend Tax \n");
		System.out.println("\t\t[04] Back to Home Page\n");
		System.out.println("\t\t[05] Exit \n");
	}
	
	public static void payableTax(){
		
		L2: while(true){

        cleanConsole();

        System.out.println("+--------------------------------------------------------------+");
        System.out.println("|                         PAYABLE TAX                          |");
        System.out.println("+--------------------------------------------------------------+\n");

        double salary = 0;

        // Input validation
        while(true){
		
            System.out.print("Enter Employee Monthly Salary : ");

            if(!input.hasNextDouble()){
                hasNext();
				continue L2;
            }

            salary = input.nextDouble();

            if(salary > 0){
                break;
            }else{
                System.out.println("\tInvalid input... Enter value greater than 0.");
            }
        }

        double tax = 0;

        if(salary <= 100000){
            System.out.println("\nYou don't have to pay Payable Tax...");
        }
        else{

            if(salary > 308333){
                tax += (salary - 308333) * 0.36;
                salary = 308333;
            }

            if(salary > 266667){
                tax += (salary - 266667) * 0.30;
                salary = 266667;
            }

            if(salary > 225000){
                tax += (salary - 225000) * 0.24;
                salary = 225000;
            }

            if(salary > 183333){
                tax += (salary - 183333) * 0.18;
                salary = 183333;
            }

            if(salary > 141667){
                tax += (salary - 141667) * 0.12;
                salary = 141667;
            }

            if(salary > 100000){
                tax += (salary - 100000) * 0.06;
            }

            System.out.println("\nTotal Payable Tax : Rs." + tax);
        }

        // Repeat or back
        L3:while(true){

            System.out.print("\nDo you want to calculate Payable Tax again (Yes/No) : ");
            String choice = input.next().trim().toLowerCase();

            if(choice.equals("yes")){
                break;
            }
            else if(choice.equals("no")){
                int action = backExit(); 
				if (action == 1) return;
            }
            else{
                invalidMsg();
                continue L3;
            }
        }
		}		
	}
	
	public static void incomeTax(){
		
		L2:while(true){

        cleanConsole();

        System.out.println("+--------------------------------------------------------------+");
        System.out.println("|                         INCOME TAX                           |");
        System.out.println("+--------------------------------------------------------------+\n");
        
        double income = 0;

        // Input validation
        while(true){

            System.out.print("Enter Annual Income : ");

            if(!input.hasNextDouble()){
                hasNext();
                continue L2;
            }

            income = input.nextDouble();

            if(income > 0){
                break;
            }else{
                System.out.println("\tInvalid input... Enter value greater than 0.");
            }
        }

        double tax = 0;

        if(income <= 1200000){
            System.out.println("\nYou don't have to pay Income Tax...");
        }
        else{

            if(income > 3700000){
                tax += (income - 3700000) * 0.36;
                income = 3700000;
            }

            if(income > 3200000){
                tax += (income - 3200000) * 0.30;
                income = 3200000;
            }

            if(income > 2700000){
                tax += (income - 2700000) * 0.24;
                income = 2700000;
            }

            if(income > 2200000){
                tax += (income - 2200000) * 0.18;
                income = 2200000;
            }

            if(income > 1700000){
                tax += (income - 1700000) * 0.12;
                income = 1700000;
            }

            if(income > 1200000){
                tax += (income - 1200000) * 0.06;
            }

            System.out.println("\nTotal Income Tax : Rs." + tax);
        }

        // Repeat or Back
        L3:while(true){

            System.out.print("\nDo you want to calculate Income Tax again (Yes/No) : ");
            String choice = input.next().trim().toLowerCase();

            if(choice.equals("yes")){
                break;
            }
            else if(choice.equals("no")){
                if(backExit()==1) return;
            }
            else{
                invalidMsg();
                continue L3;
            }
        }
		}
	}
	
	public static void ssclTax(){
		
		L1:while(true) { // Outer loop for repeating calculation

        cleanConsole();

        System.out.println("+--------------------------------------------------------------+");
        System.out.println("|                      SSCL TAX                                 |");
        System.out.println("+--------------------------------------------------------------+\n");

        double goodsValue = 0;

        // Input validation
        while(true){
            System.out.print("Enter Value of Goods : ");

            if(!input.hasNextDouble()){
                hasNext();
                continue L1;
            }

            goodsValue = input.nextDouble();

            if(goodsValue > 0){
                break;
            } else {
                System.out.println("\tInvalid input... Enter a value greater than 0.");
            }
        }

        // Step 1: Calculate Sale Tax
        double saleTax = goodsValue * 0.025;
        double valueAfterSaleTax = goodsValue + saleTax;

        // Step 2: Calculate VAT
        double vat = valueAfterSaleTax * 0.15;

        // Total SSCL Tax
        double totalSSCL = saleTax + vat;

        System.out.println("\nSale Tax (2.5%) : Rs." + saleTax);
        System.out.println("VAT (15%)       : Rs." + vat);
        System.out.println("Total SSCL Tax  : Rs." + totalSSCL);

        // Repeat or Back to Home
        L2: while(true){
            System.out.print("\nDo you want to calculate SSCL Tax again (Yes/No) : ");
            String choice = input.next().trim().toLowerCase();

            if(choice.equals("yes")){
                break; // repeat calculation
            } else if(choice.equals("no")){
                int action = backExit(); 
                if(action == 1) return; // go back to main menu
            } else {
                invalidMsg();
                continue L2;
            }
          }
       }	
	}
	
	public static void leasingPayment(){
		
		cleanConsole();
		
		System.out.println("+--------------------------------------------------------------+");
		System.out.println("|                      LEASING PAYMENT                         |");
		System.out.println("+--------------------------------------------------------------+ \n");
		
		System.out.println("\t\t[01] Calculate Monthly Installment \n");
		System.out.println("\t\t[02] Search Leasing Category \n");
		System.out.println("\t\t[03] Find Leasing Amount \n");
		System.out.println("\t\t[04] Back To Home Page \n");
		System.out.println("\t\t[05] Exit \n");
		
	}
	
	public static void homePage(){
		
		cleanConsole();
		
		System.out.println("\t\t\t\t\t\t _   _____  _______ _______         ");
		System.out.println("\t\t\t\t\t\t|  \\/     \\|       |       \\     ");
		System.out.println("\t\t\t\t\t\t \\$| $$$$$$| $$$$$$$\\$$$$$$$     ");                      
		System.out.println("\t\t\t\t\t\t|  | $$  \\$| $$__     | $$        ");                                       
		System.out.println("\t\t\t\t\t\t| $| $$    | $$  \\    | $$        ");
		System.out.println("\t\t\t\t\t\t| $| $$   _| $$$$$    | $$         ");
		System.out.println("\t\t\t\t\t\t| $| $$__/ | $$____   | $$         "); 
		System.out.println("\t\t\t\t\t\t| $$\\$$   $| $$    \\  | $$       ");
		System.out.println("\t\t\t\t\t\t \\$$ \\$$$$$\\$$$$$$$$  \\ $$ \n\n");  
		
		System.out.println(" _______            __    __     _____              _         _____   _    _   _                  _______    ____    _____                        ");
		System.out.println("|__   __|    /\\     \\ \\  / /    / ____|     /\\     | |       / ____| | |  | | | |          /\\    |__   __|  / __ \\  |  __ \\                ");
		System.out.println("   | |      /  \\     \\ \\/ /    | |         /  \\    | |      | |      | |  | | | |         /  \\      | |    | |  | | | |__) |                 ");
		System.out.println("   | |     / /\\ \\     >  <     | |        / /\\ \\   | |      | |      | |  | | | |        / /\\ \\     | |    | |  | | |  _  /                 ");
		System.out.println("   | |    / ____ \\   / /\\ \\    | |____   / ____ \\  | |____  | |____  | |__| | | |____   / ____ \\    | |    | |__| | | | \\ \\                ");
		System.out.println("   |_|   /_/    \\_\\ /_/  \\_\\    \\_____| /_/    \\_\\ |______|  \\_____|  \\____/  |______| /_/    \\_\\   |_|     \\____/  |_|  \\_\\      \n");
		System.out.println("===============================================================================================================================\n\n");
		
		System.out.println("\t [01] Withholding Tax\n");
		System.out.println("\t [02] Payable Tax\n");
		System.out.println("\t [03] Income Tax\n");
		System.out.println("\t [04] Social Security Contribution Levy (SSCL) Tax\n");
		System.out.println("\t [05] Leasing Payment\n");
		System.out.println("\t [06] Exit\n");
		
		
	}
	
	public static void calMonthlyInstallment(){
		
		L1:while (true) {
			
        cleanConsole();
        
        System.out.println("+--------------------------------------------------------------+");
        System.out.println("|                   CALCULATE MONTHLY INSTALLMENT              |");
        System.out.println("+--------------------------------------------------------------+\n");

        double leaseAmount = 0;
        double annualInterest = 0;
        int years = 0;

        // Lease Amount input validation
        while (true) {
            System.out.print("Enter Lease Amount: ");
            if (!input.hasNextDouble()) {
                hasNext();
                continue L1;
            }
            leaseAmount = input.nextDouble();
            if (leaseAmount > 0) break;
            else System.out.println("Lease Amount must be greater than 0.");
        }

        // Annual Interest input validation
        L2:while (true) {
            System.out.print("Enter Annual Interest Rate (in %): ");
            if (!input.hasNextDouble()) {
                hasNext();
                continue L2;
            }
            annualInterest = input.nextDouble();
            if (annualInterest > 0) break;
            else System.out.println("Interest rate must be greater than 0%.");
        }

        // Number of years input validation
        L3:while (true) {
            System.out.print("Enter Number of Years (max 5): ");
            if (!input.hasNextInt()) {
                hasNext();
                continue L3;
            }
            years = input.nextInt();
            if (years > 0 && years <= 5) break;
            else System.out.println("Number of years must be 1 to 5.");
        }

        // Calculate monthly installment
        int n = years * 12;
        double i = annualInterest / 100 / 12;
        double monthlyInstallment = leaseAmount * i / (1 - (1 / Math.pow(1 + i, n)));

        System.out.printf("\nMonthly Leasing Installment: Rs.%.2f\n", monthlyInstallment);

        // Repeat or back to Leasing menu
        L4: while (true) {
            System.out.print("\nDo you want to calculate again (Yes/No): ");
            String choice = input.next().trim().toLowerCase();
            
            if (choice.equals("yes")) {
                break; // repeat calculation
            } else if (choice.equals("no")) {
                int action = backExit(); 
                if(action == 1) return;
            } else {
                invalidMsg();
                continue L4;
            }
        }
    }
	}
	
	public static void searchLeasingCategory(){
		
		L1:while (true) {
			
        cleanConsole();
        
        System.out.println("+--------------------------------------------------------------+");
        System.out.println("|                  SEARCH LEASING CATEGORY                     |");
        System.out.println("+--------------------------------------------------------------+\n");

        double leaseAmount = 0;
        double annualInterest = 0;

        // Lease Amount input validation
        while (true) {
            System.out.print("Enter Lease Amount: ");
            if (!input.hasNextDouble()) {
                hasNext();
                continue L1;
            }
            leaseAmount = input.nextDouble();
            if (leaseAmount > 0) break;
            else System.out.println("Lease Amount must be greater than 0.");
        }

        // Annual Interest input validation
        L2:while (true) {
            System.out.print("Enter Annual Interest Rate (in %): ");
            if (!input.hasNextDouble()) {
                hasNext();
                continue L2;
            }
            annualInterest = input.nextDouble();
            if (annualInterest > 0) break;
            else System.out.println("Interest rate must be greater than 0%.");
        }

        // Display monthly payments for 3, 4, and 5 years
        System.out.println("\nMonthly Leasing Installments:");
        
        System.out.println("\nLeasing Plans:");
		System.out.println("------------------------------------------------");
        
        for (int years = 3; years <= 5; years++) {
            int n = years * 12;               // number of months
            double i = annualInterest / 100 / 12;  // monthly interest
            double monthlyInstallment = leaseAmount * i / (1 - (1 / Math.pow(1 + i, n)));
            System.out.printf("%d years: Rs. %.2f per month\n", years, monthlyInstallment);
        }
        System.out.println("------------------------------------------------");

        // Ask user to repeat or go back
        L3: while (true) {
            System.out.print("\nDo you want to try again (Yes/No): ");
            String choice = input.next().trim().toLowerCase();
            if (choice.equals("yes")) {
                break; // repeat input
            } else if (choice.equals("no")) {
                int action = backExit(); 
                if(action == 1) return;
            } else {
                invalidMsg();
                continue L3;
            }
        }
    }
	}
	
	public static void findLeasingAmount(){
		
		L1:while (true) {
			
        cleanConsole();
        
        System.out.println("+--------------------------------------------------------------+");
        System.out.println("|                   FIND LEASING AMOUNT                        |");
        System.out.println("+--------------------------------------------------------------+\n");

        double monthlyPayment = 0;
        double annualInterest = 0;
        int years = 0;

        // Monthly Payment input validation
        while (true) {
            System.out.print("Enter Monthly Lease Payment Amount: ");
            if (!input.hasNextDouble()) {
                hasNext();
                continue L1;
            }
            monthlyPayment = input.nextDouble();
            if (monthlyPayment > 0) break;
            else System.out.println("Monthly payment must be greater than 0.");
        }

        // Annual Interest input validation
        L2:while (true) {
            System.out.print("Enter Annual Interest Rate (in %): ");
            if (!input.hasNextDouble()) {
                hasNext();
                continue L2;
            }
            annualInterest = input.nextDouble();
            if (annualInterest > 0) break;
            else System.out.println("Interest rate must be greater than 0%.");
        }

        // Number of Years input validation
        L3:while (true) {
            System.out.print("Enter Number of Years (max 5): ");
            if (!input.hasNextInt()) {
                hasNext();
                continue L3;
            }
            years = input.nextInt();
            if (years > 0 && years <= 5) break;
            else System.out.println("Number of years must be between 1 and 5.");
        }

        // Calculation
        int n = years * 12;               // total months
        double i = annualInterest / 100 / 12;  // monthly interest
        double leaseAmount = monthlyPayment * (1 - (1 / Math.pow(1 + i, n))) / i;

        System.out.printf("\nTotal Leasing Amount available: Rs. %.2f\n", leaseAmount);

        // Ask user to repeat or go back
        L4: while (true) {
            System.out.print("\nDo you want to calculate again (Yes/No): ");
            String choice = input.next().trim().toLowerCase();
            if (choice.equals("yes")) {
                break; // repeat
            } else if (choice.equals("no")) {
                int action = backExit(); 
                if(action == 1) return;
            } else {
                invalidMsg();
                continue L4;
            }
        }
    }
	}
	
	public static void main (String args[]){
		
		L1:do{
			homePage();
			int option = enterOption();
			
			if(option==1){
				
				L2:while(true){
					withholdingTax();
					int option2 = enterOption();
					
					if(option2==1){
						rentTax();
					}else if(option2==2){
						bankInterestTax();
					}else if(option2==3){
						dividendTax();
					}else if(option2==4){
						break;
					}else if(option2==5){
						exit();
					}else{
						invalidMsg();
						continue L2;
					}
				}
				
			}else if(option==2){
				payableTax();
			
			}else if(option==3){
				incomeTax();
				
			}else if(option==4){
				ssclTax();
				
			}else if(option==5){
				L3:while(true){
					leasingPayment();
					int option3 = enterOption();
					
					if(option3 == 1){
						calMonthlyInstallment();
					}else if(option3 == 2){
						searchLeasingCategory();
					}else if(option3 == 3){
						findLeasingAmount();
					}else if(option3==4){
						break ;
					}else if(option3 == 5){
						exit();
					}else{
						invalidMsg();
						continue L3;
					}
				}
				
			}else if(option==6){
				exit();
				
			}else{
				invalidMsg();
				continue L1;
			}
		}while(true);
	}
}
