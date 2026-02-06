import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Bank {
   private int accountNo = 1;
   private String bankName;
   private List<User> users;
   private Scanner sc;

   public Bank(String bankName) {
       users = new ArrayList<>();
       sc = new Scanner(System.in);
       this.bankName = bankName;
   }

   public void start() {
       System.out.println("Welcome to " + this.bankName);
       while(true) {
           System.out.println("************ BANKING APPLICATION ************");
           System.out.println("1. create Account.");
           System.out.println("2. deposit.");
           System.out.println("3. withdraw.");
           System.out.println("4. reset pin.");
           System.out.println("5. account details");
           System.out.println("6. exit.");
           System.out.print("Enter choice : ");
           int choice = sc.nextInt();

           switch (choice) {
               case 1:
                   createAccount();
                   break;
               case 2:
                   deposit();
                   break;
               case 3:
                   withdraw();
                   break;
               case 4:
                   setPin();
                   break;
               case 5:
                   accountEnquiry();
                   break;
               case 6:
                   System.out.println("Thanks for visiting "+bankName+" !!");
                   return;

               default:
                   System.out.println("Invalid choice!!");

           }
       }
   }


   public void createAccount() {

       System.out.print("Enter Name: ");
       String name = sc.next();
       System.out.print("Enter Address: ");
       String address = sc.next();
       System.out.println();

       Account account = new Account(accountNo++, 0);
       User user = new User(name, account, address);

       System.out.println("Account created successfully for " +name+" , account No: "+account.getAccountNo());
       users.add(user);
   }

   public void accountEnquiry() {
       System.out.print("Enter account No: ");
       int accountNo = sc.nextInt();
       System.out.print("Enter Pin: ");
       int pin = sc.nextInt();
       User user = null;
       for(User u : users) {
           if(u.getAccount().getAccountNo() == accountNo) {
               user = u;
               break;
           }
       }

       if(!validateUser(user, pin)) {
           return;
       }

       System.out.println(user);
   }

   public void withdraw() {
       System.out.print("Enter account No: ");
       int accountNo = sc.nextInt();
       System.out.print("Enter Pin: ");
       int pin = sc.nextInt();
       System.out.print("Enter amount to withdraw: ");
       int amount = sc.nextInt();
       System.out.println();
       User user = null;
       for(User u : users) {
           if(u.getAccount().getAccountNo() == accountNo) {
               user = u;
               break;
           }
       }

       if(!validateUser(user, pin)) {
           return;
       }

       if(user.getAccount().withDraw(amount)) {
           System.out.println(amount + " withdrawn successfully!!");
           return;
       }
       System.out.println("Not enough balance!!");
   }

   public boolean validateUser(User user, int pin) {
       if(user == null) {
           System.out.println("Account does not exists!!");
           return false;
       }

       if(!user.getAccount().isResetPin()) {
           System.out.println("Please reset pin!!");
           return false;
       }

       if(user.getAccount().getPin() != pin) {
           System.out.println("Transaction failed!!");
           return false;
       }
       return true;
   }

   public void deposit() {
       System.out.print("Enter account No: ");
       int accountNo = sc.nextInt();
       System.out.println();
       System.out.print("Enter Pin: ");
       int pin = sc.nextInt();
       System.out.println();
       System.out.println("Enter amount to deposit: ");
       int amount = sc.nextInt();
       User user = null;
       for(User u : users) {
           if(u.getAccount().getAccountNo() == accountNo) {
               user = u;
               break;
           }
       }

       if(!validateUser(user, pin)) {
           return;
       }

       user.getAccount().deposit(amount);
       System.out.println(amount + " deposited successfully!!");
   }

   public void setPin() {
       System.out.print("Enter account No: ");
       int accountNo = sc.nextInt();
       System.out.println();
       System.out.print("Enter Pin: ");
       int pin = sc.nextInt();
       System.out.println();
       User user = null;
       for(User u : users) {
           if(u.getAccount().getAccountNo() == accountNo) {
               user = u;
               break;
           }
       }

       if(user == null) {
           System.out.println("Account does not exists!!");
           return;
       }

       user.getAccount().setPin(pin);
       System.out.println("Pin set successfully!!");
   }


}
