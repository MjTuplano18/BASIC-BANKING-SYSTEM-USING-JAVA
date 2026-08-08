import model.Account;
import model.Transaction;
import model.DataStorage;
import java.util.Scanner;
import java.util.List;



public class Main {
    public static void main(String[] args){

        List<Account> accounts= DataStorage.loadAccounts();
        Scanner scanner = new Scanner(System.in);


        showHeader();
        System.out.println("Welcome to Onion Bank");

        // choices will show if the user didnt choose the exit
        boolean exit = false;
        while(!exit){
            showMode();
            System.out.print("Enter your choice:");
        try {

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice){
                case 1:
                    //
                    Account accountToDeposit = findAccount(accounts, scanner);

                    if(accountToDeposit != null){
                        System.out.println("Please enter an amount to deposit: ");
                        double amount = scanner.nextDouble();
                        scanner.nextLine();

                        accountToDeposit.deposit(amount);
                        System.out.println("Deposit Succesful. Your new balance is: $" + accountToDeposit.getBalance());

                    } else{
                        System.out.println("Deposit failed. Enter a valid number.");

                    }
                    break;

                case 2:
                    Account accountToWithdraw = findAccount(accounts,scanner);
                    if (accountToWithdraw != null){
                        System.out.println("Enter the amount to withdraw: ");
                        try{
                             double withdrawAmount = scanner.nextDouble();
                        scanner.nextLine();

                        if(withdrawAmount <= 0){

                            System.out.println("Invalid amount. Please enter a positive number to withdraw");

                        } else {

                            if (accountToWithdraw.withdraw(withdrawAmount)) {
                                System.out.println("Withdraw succcesful. New balance is: $" + accountToWithdraw.getBalance());

                            } else {
                                System.out.println("Withdrawal failed. Insufficient balance.");
                            }
                        }

                        } catch(java.util.InputMismatchException e){
                            System.out.println("Invalid input. Please enter a valid number");
                            scanner.nextLine(); // critical : clear the bad input
                        }

                    }else {
                        System.out.println("Account not found.");
                    }

                    break;

                case 3:
                    Account accountToCheck = findAccount(accounts, scanner);

                    if (accountToCheck != null){
                        System.out.println("Account found. The current balance is: $" + accountToCheck.getBalance());
                    }
                    break;

                case 4:
                    System.out.print("Enter your desired account number: ");
                    String accNumber = scanner.nextLine().trim();

                    if (accNumber.isEmpty()) {
                        System.out.println("Account number cannot be empty.");
                        break;
                    }

                    boolean accountExists = false;
                    for (Account existingAccount : accounts) {
                        if (existingAccount.getAccountNumber().equals(accNumber)) {
                            accountExists = true;
                            break;
                        }
                    }

                    if (accountExists) {
                        System.out.println("Error: An account with that number already exists. Please use a unique number.");
                    } else {
                        System.out.print("Enter your account name: ");
                        String accName = scanner.nextLine().trim();

                        if (accName.isEmpty()) {
                            System.out.println("Account name cannot be empty.");
                            break;
                        }

                        Account newAccount = new Account(accNumber, accName);
                        accounts.add(newAccount);
                        DataStorage.saveAccounts(accounts);

                        showCreatedHeader();
                        System.out.println("Account created successfully!");
                    }
                    break;

                case 5:
                    Account accountToView = findAccount(accounts, scanner);
                    if(accountToView != null){
                        System.out.println("\n------ Transaction History for" + accountToView.getAccountName()+ "-----");
                        if(accountToView.getTransactions().isEmpty()){
                            System.out.println("No transactions found for this account.");
                        } else {
                            for (Transaction t : accountToView.getTransactions()){
                                System.out.println(t);
                            }
                        }

                    }
                    break;

                case 6:
                    System.out.println("-----Transfer Funds -----");

                    System.out.println("Select the account to transfer FROM: ");
                    Account sourceAccount = findAccount( accounts, scanner);


                    System.out.println("Select the account to transfer TO: ");
                    Account destinationAccount = findAccount( accounts, scanner);

                    if(sourceAccount != null && destinationAccount != null){

                        if(sourceAccount == destinationAccount){
                            System.out.println("Cannot transfer to the same account. Please choose another account");

                        } else {
                            // the accounts are valid and different
                            // we will ask for the amount here next
                            System.out.println("Enter the amount to transfer: ");
                            try{
                                double transferAmount = scanner.nextDouble();
                                scanner.nextLine();
                                // try to withdraw first to the sourceAccount with the transferAmount
                                if(sourceAccount.withdraw(transferAmount)) {
                                    // if withdrawal is succesfull, then deposit into the destination.
                                    destinationAccount.deposit(transferAmount);

                                    System.out.println("Transfer succesful!");
                                    System.out.println("New balance for " + sourceAccount.getAccountName() + "is "+ "$" + sourceAccount.getBalance());
                                    System.out.println("New balance for " + destinationAccount.getAccountName() + "is " + "$" + destinationAccount.getBalance());

                                }

                            } catch (java.util.InputMismatchException e){
                                System.out.println("Invalid input. Please enter a valid number! ");
                                scanner.nextLine();
                            }


                        }
                    } else {
                        // this else statement will check if it will not pass to the first if
                        System.out.println("One or both accounts could not be found. Transfer cancelled");

                    }
                    break;

                case 7:
                    DataStorage.saveAccounts(accounts);
                    exit = true;
                    System.out.println("Thank you for using Onion Bank! Goodbye!");
                    break;

                default:
                    System.out.print("Invalid choice, Please try again. ");
            }
        } catch (java.util.InputMismatchException e){
            // this code runs only if the user did not enter an integer
            System.out.println("Invalid input. Please enter a number, not text! ");
            scanner.nextLine();
        }


        }


        showGoodbye();
        scanner.close();


    }

    public static void showHeader(){
          System.out.println("====== Onion Bank System ======");
    }

    public static void showCreatedHeader(){
        System.out.println("BANK ACCOUNT CREATED");

    }

    public static void showGoodbye(){
        System.out.println("Thank you for using Onion Bank System! ");
    }


    public static void showMode(){
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Check Balance");
        System.out.println("4. Create Account");
        System.out.println("5. View Transaction History");
        System.out.println("6. Transfer Funds"); // Add this new line
        System.out.println("7. Exit");
    }
    // helper method to find an account
    public static Account findAccount(List<Account> accounts, Scanner scanner){
        System.out.println("\n----- Your Accounts---");
        if(accounts.isEmpty()){
            System.out.println("No accounts found. Please create another one");
            return null;

        }
        //display all accounts with their index
        for (int i = 0; i < accounts.size(); i++){
           System.out.println((i + 1) + ". " + accounts.get(i).getAccountNumber() + " (" + accounts.get(i).getAccountName() + ")");
        }
        System.out.print("\n Enter the account number you want to use: ");
        String accNumToFind = scanner.nextLine();

        // Search for the account in the list
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accNumToFind)) {
                return acc; // Return the found account object
            }
        }

        System.out.println("Account not found.");
        return null; // Return null if no account matched
    }


}
