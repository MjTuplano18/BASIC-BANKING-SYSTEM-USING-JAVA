package model;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DataStorage {

    private static final String ACCOUNTS_FILE = "accounts.csv";

    /**
     * Saves the list of accounts to a csv file
     * This method will overwrite the existing file with the new data
     * @param accounts the list of account objects to save
     */

   public static void saveAccounts(List<Account> accounts) {
    // This is a "try-with-resources" block. It automatically closes the file writer for us.
    try (FileWriter writer = new FileWriter(ACCOUNTS_FILE)) {
        for (Account account : accounts) {
            // We format the data as a CSV line: number,name,balance
            String line = String.format("%s,%s,%.2f\n",
                    account.getAccountNumber(),
                    account.getAccountName(),
                    account.getBalance());
            writer.write(line);
        }
        System.out.println("Accounts saved successfully to " + ACCOUNTS_FILE);
    } catch (IOException e) {
        // This will run if there's an error writing to the file (e.g., permissions issue)
        System.err.println("Error saving accounts to file: " + e.getMessage());
        e.printStackTrace(); // This prints the detailed error for the developer.
    }
}

    /**
     * Loads the list of accounts from a csv file.
     * If the file does not exist, it returns an empty list
     * @return A list of account objects
     */
    public static List<Account> loadAccounts(){
        // file reading logic here

        List<Account> loadedAccounts = new ArrayList<>();
        File file = new File(ACCOUNTS_FILE);
        // check if the file exist
        if(!file.exists()) {
            System.out.println("No existing file found. Starting fresh. ");
            return loadedAccounts; // return the empty list
        }
try (Scanner fileScanner = new Scanner(file)) {
        while (fileScanner.hasNextLine()) {
            String line = fileScanner.nextLine();
            String[] parts = line.split(","); // Split the CSV line by the comma

            // We expect 3 parts: accountNumber, accountName, balance
            if (parts.length == 3) {
                String accountNumber = parts[0];
                String accountName = parts[1];
                double balance = Double.parseDouble(parts[2]); // Convert the string balance back to a double

                // Create a new Account object and add it to our list
                Account account = new Account(accountNumber, accountName, balance);
                loadedAccounts.add(account);
            }
        }
        System.out.println("Successfully loaded " + loadedAccounts.size() + " account(s) from " + ACCOUNTS_FILE);
    } catch (java.io.FileNotFoundException e) {
        // This case is already handled by file.exists(), but it's good practice to have it.
        System.err.println("Data file not found, starting fresh.");
    } catch (NumberFormatException e) {
        // This will happen if the balance in the file is not a valid number.
        System.err.println("Error parsing a number from the data file. The file might be corrupted.");
    }

    return loadedAccounts;




    }


}
