package service;

import domains.*;
import repository.*;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Menu {
    Scanner sc = new Scanner(System.in);
    public static boolean mainMenu = true;
    public static boolean loginMenu = true;
    public static boolean cardMenu = true;
    public static boolean financialTransactionMenu = true;
    private Connection con;
    UserServiceImpl userServiceImpl = new UserServiceImpl(new UserRepositoryImpl(con));
    BankAccountServiceImpl bankAccountService = new BankAccountServiceImpl(new BankAccountRepositoryImpl(con));
    BankServiceImpl bankServiceImpl = new BankServiceImpl(new BankRepositoryImpl(con));
    CardServiceImpl cardServiceImpl = new CardServiceImpl(new cardRepositoryImpl(con));
    TransactionServiceImpl transactionServiceImpl = new TransactionServiceImpl(new TransactionRepositoryImpl(con));

    public void menu(Connection con) {
        this.con = con;
    };

    public void mainMenu() {
        System.out.println("1.register");
        System.out.println("2.login");
        System.out.println("3.exit");
        int choice = sc.nextInt();
        getMainMenuOrder(choice);
    }

    public void getMainMenuOrder(int choice) {
        switch (choice) {
            case 1:
                register();
                break;
            case 2:
                Menu.loginMenu = true;
                loginTo();
                break;
            case 3:
                Menu.mainMenu = false;
                break;
        }
    }

    private void register() {
        System.out.println("Enter your name: ");
        String name = sc.next();
        System.out.println("Enter your lastName: ");
        String lastName = sc.next();
        System.out.println("Enter your age: ");
        int age = sc.nextInt();
        System.out.println("Enter your username: ");
        String username = sc.next();
        System.out.println("Enter your password: ");
        String password = sc.next();
        boolean validateUserPass = userServiceImpl.validateUsernameAndPassword(username, password);
        if (!validateUserPass) {
            User user = new User(name, lastName, age, username, password);
            userServiceImpl.create(user);
            Bank bank = getOrCreateBank();
            createBankAccount(user, bank);
            mainMenu();
        } else {
            System.out.println("try with different username and password already exists!");
            getMainMenuOrder(1);
        }

    }

    private Bank getOrCreateBank() {
        System.out.println("Enter your bank name: ");
        String name = sc.next();
        System.out.println("Enter your branch number: ");
        String branchNumber = sc.next();
        Bank bank = bankServiceImpl.getBankByNameAndBranchNumber(name, branchNumber);
        if (bank == null) {
            bank = new Bank(name, branchNumber);
            bankServiceImpl.create(bank);
        }
        return bank;
    }

    private void createBankAccount(User user, Bank bank) {
        System.out.println("Enter your bank account number: ");
        String bankAccountNumber = sc.next();
        System.out.println("Enter your bank account balance: ");
        double bankAccountBalance = sc.nextDouble();
        if (!bankAccountService.existBankAccountByAccountNumber(bankAccountNumber)) {
            BankAccount bankAccount = new BankAccount(bankAccountNumber, bankAccountBalance, user, bank);
            bankAccountService.create(bankAccount);
        } else {
            System.out.println("try with different bank account number!");
            createBankAccount(user, bank);
        }
    }

    private void loginTo() {
        System.out.println("Enter your username: ");
        String username = sc.next();
        System.out.println("Enter your password: ");
        String password = sc.next();
        boolean validateUserPass = userServiceImpl.validateUsernameAndPassword(username, password);
        if (validateUserPass) {
            User userByUsername = userServiceImpl.findUserByUsername(username);
            loginMenu(userByUsername);
        } else {
            System.out.println("Invalid username or password");
            getMainMenuOrder(2);
        }
    }

    private void loginMenu(User user) {
        System.out.println("1.card");
        System.out.println("2.financial transactions");
        System.out.println("3.back to main menu");
        System.out.println("4.Exit");
        int choice = sc.nextInt();
        getLoginMenuOrder(choice, user);
    }

    private void getLoginMenuOrder(int choice, User user) {
        switch (choice) {
            case 1:
                Menu.cardMenu = true;
                cardMenu(user);
                break;
            case 2:
                Menu.financialTransactionMenu = true;
                financialTransactionMenu(user);
                break;
            case 3:
                Menu.mainMenu = true;
                Menu.loginMenu = false;
                mainMenu();
                break;
            case 4:
                Menu.mainMenu = false;
                Menu.loginMenu = false;
                break;
        }
    }

//    1 انتقال وجه عادی )کارت به کارت(
//.2 انتقال وجه پایا انفرادی )شخصی(
//            .3 انتقال وجه پایا دسته ای
//.4 انتقال وجه ساتنا
//1
//    سقف و کارمزد انتقا

    private void financialTransactionMenu(User user) {
        System.out.println("1.normal transfer (card to card):");
        System.out.println("2.paya single transfer:");
        System.out.println("3.paya group transfer:");
        System.out.println("4.satna transfer:");
        System.out.println("5.back to login menu");
        System.out.println("6.Exit");
        int choice = sc.nextInt();
        financialAction(choice, user);
    }

    private void financialAction(int choice, User user) {
        switch (choice) {
            case 1:
                cardToCardTransfer(user);
                break;
            case 2:
                payaSingleTransfer(user);
                break;
            case 3:
                payaGroupTransfer(user);
                break;
            case 4:
                satnaTransfer(user);
                break;
            case 5:
                Menu.loginMenu = true;
                Menu.financialTransactionMenu = false;
                break;
            case 6:
                Menu.mainMenu = false;
                Menu.loginMenu = false;
                Menu.financialTransactionMenu = false;
                break;
        }
    }

    private void satnaTransfer(User user) {
        System.out.println("Enter your account number: ");
        String accountNumber = sc.next();
        System.out.println("Enter destination account number: ");
        String destinationAccountNumber = sc.next();
        System.out.println("Enter payment amount: ");
        double amount = sc.nextDouble();
        BankAccount senderBankAccountByAccountNumber = bankAccountService.findBankAccountByAccountNumber(accountNumber);
        BankAccount recipientBankAccountByAccountNumber = bankAccountService.findBankAccountByAccountNumber(destinationAccountNumber);
        if (senderBankAccountByAccountNumber != null && recipientBankAccountByAccountNumber != null) {
            Transaction transaction = new Transaction(amount,
                    senderBankAccountByAccountNumber,
                    recipientBankAccountByAccountNumber);
            transactionServiceImpl.create(transaction);
            double amountWithFee = amount * SatnaTransaction.OF_TOTAL;
            if (amountWithFee > senderBankAccountByAccountNumber.getBalance()) {
                bankAccountService.updateBankAccountBalance((senderBankAccountByAccountNumber.getBalance() - amountWithFee), senderBankAccountByAccountNumber.getAccountNumber());
                bankAccountService.updateBankAccountBalance((recipientBankAccountByAccountNumber.getBalance() + amount), senderBankAccountByAccountNumber.getAccountNumber());
                transactionServiceImpl.updateStatusEnum(TransactionStatus.SUCCESS);
                financialTransactionMenu(user);
            } else {
                System.out.println("not success");
                transactionServiceImpl.updateStatusEnum(TransactionStatus.FAIL);
                financialTransactionMenu(user);
            }
        }
    }

    private void payaGroupTransfer(User user) {
        System.out.println("Enter your account number: ");
        String accountNumber = sc.next();
        System.out.println("Enter destination accounts number: ");
        int destinationAccountNumbers = sc.nextInt();
        List<String> accounts = new ArrayList<>(destinationAccountNumbers);
        for (int i = 0; i < destinationAccountNumbers; i++) {
            accounts.add(sc.next());
        }
        System.out.println("Enter payment amount: ");
        double amount = sc.nextDouble();
        double totalPersonOver10 = 0;
        BankAccount senderBankAccountByAccountNumber = bankAccountService.findBankAccountByAccountNumber(accountNumber);
        if (destinationAccountNumbers > 10) {
            totalPersonOver10 = PayaTransaction.ABOVE_10PERSON_PER_PERSON * destinationAccountNumbers;
        }
        if (amount + 12000 + totalPersonOver10 > senderBankAccountByAccountNumber.getBalance()) {
            bankAccountService.updateBankAccountBalance((senderBankAccountByAccountNumber.getBalance() - totalPersonOver10), senderBankAccountByAccountNumber.getAccountNumber());
            for (int i = 0; i < destinationAccountNumbers; i++) {
                BankAccount recipientBankAccountByAccountNumber = bankAccountService.findBankAccountByAccountNumber(accounts.get(i));
                if (senderBankAccountByAccountNumber != null && recipientBankAccountByAccountNumber != null) {
                    Transaction transaction = new Transaction(amount,
                            senderBankAccountByAccountNumber,
                            recipientBankAccountByAccountNumber);
                    transactionServiceImpl.create(transaction);
                    bankAccountService.updateBankAccountBalance((recipientBankAccountByAccountNumber.getBalance() + amount), senderBankAccountByAccountNumber.getAccountNumber());
                    transactionServiceImpl.updateStatusEnum(TransactionStatus.SUCCESS);
                }else {
                    System.out.println("Invalid account number");
                    financialTransactionMenu(user);
                }
            }
            financialTransactionMenu(user);
        } else {
            System.out.println("not enough money");
            transactionServiceImpl.updateStatusEnum(TransactionStatus.FAIL);
            financialTransactionMenu(user);
        }
    }

    private void payaSingleTransfer(User user) {
        System.out.println("Enter your account number: ");
        String accountNumber = sc.next();
        System.out.println("Enter destination account number: ");
        String destinationAccountNumber = sc.next();
        System.out.println("Enter payment amount: ");
        double amount = sc.nextDouble();
        BankAccount senderBankAccountByAccountNumber = bankAccountService.findBankAccountByAccountNumber(accountNumber);
        BankAccount recipientBankAccountByAccountNumber = bankAccountService.findBankAccountByAccountNumber(destinationAccountNumber);
        if (senderBankAccountByAccountNumber != null && recipientBankAccountByAccountNumber != null) {
            Transaction transaction = new Transaction(amount,
                    senderBankAccountByAccountNumber,
                    recipientBankAccountByAccountNumber);
            transactionServiceImpl.create(transaction);
            if (amount * 0.001 > senderBankAccountByAccountNumber.getBalance()) {
                double amountWithFee = amount * 0.001;
                bankAccountService.updateBankAccountBalance((senderBankAccountByAccountNumber.getBalance() - amountWithFee), senderBankAccountByAccountNumber.getAccountNumber());
                bankAccountService.updateBankAccountBalance((recipientBankAccountByAccountNumber.getBalance() + amount), senderBankAccountByAccountNumber.getAccountNumber());
                transactionServiceImpl.updateStatusEnum(TransactionStatus.SUCCESS);
                financialTransactionMenu(user);
            } else {
                System.out.println("not success");
                transactionServiceImpl.updateStatusEnum(TransactionStatus.FAIL);
                financialTransactionMenu(user);
            }
        }

    }

    private void cardToCardTransfer(User user) {

        System.out.println("Enter your card number: ");
        String cardNumber = sc.next();
        System.out.println("Enter destination card number: ");
        String destinationCardNumber = sc.next();
        System.out.println("Enter amount to transfer: ");
        double amount = sc.nextDouble();

        if (cardNumber.equals(destinationCardNumber)) {
            System.out.println("try with different card number!");
            financialTransactionMenu(user);
        }
        if (cardServiceImpl.alreadyExistCardNumber(cardNumber) && cardServiceImpl.alreadyExistCardNumber(destinationCardNumber)) {
            BankAccount bankAccountBySenderCardNumber = cardServiceImpl.findBankAccountByCardNumber(cardNumber);
            BankAccount bankAccountByRecieverCardNumber = cardServiceImpl.findBankAccountByCardNumber(destinationCardNumber);
            Transaction transaction = new Transaction(amount, bankAccountBySenderCardNumber, bankAccountByRecieverCardNumber);
            transactionServiceImpl.create(transaction);

            if (amount > 150000000) {
                System.out.println("try with different method!");
                transactionServiceImpl.updateStatusEnum(TransactionStatus.FAIL);
                financialTransactionMenu(user);
            } else {
                if (bankAccountBySenderCardNumber.getBank().getBankName().
                        equals(bankAccountByRecieverCardNumber.getBank().getBankName())) {
                    if (amount > bankAccountBySenderCardNumber.getBalance()) {
                        System.out.println("not enough money in your account!");
                        transactionServiceImpl.updateStatusEnum(TransactionStatus.FAIL);
                        financialTransactionMenu(user);
                    } else {
                        bankAccountService.updateBankAccountBalance((bankAccountBySenderCardNumber.getBalance() - amount), bankAccountBySenderCardNumber.getAccountNumber());
                        bankAccountService.updateBankAccountBalance((bankAccountByRecieverCardNumber.getBalance() + amount), bankAccountByRecieverCardNumber.getAccountNumber());
                        transactionServiceImpl.updateStatusEnum(TransactionStatus.SUCCESS);
                    }
                } else {
                    if (amount * 1.001 > bankAccountBySenderCardNumber.getBalance()) {
                        System.out.println("not enough money in your account!");
                        transactionServiceImpl.updateStatusEnum(TransactionStatus.FAIL);
                        financialTransactionMenu(user);
                    } else {
                        if (amount > 10000000) {
                            double amountWithFee = amount + NormalTransaction.ABOVE10 + (NormalTransaction.ABOVE10PER1 * (amount - 10000000) / 1000000);
                            bankAccountService.updateBankAccountBalance((bankAccountBySenderCardNumber.getBalance() - amountWithFee), bankAccountBySenderCardNumber.getAccountNumber());
                            bankAccountService.updateBankAccountBalance((bankAccountByRecieverCardNumber.getBalance() + amount), bankAccountByRecieverCardNumber.getAccountNumber());
                            transactionServiceImpl.updateStatusEnum(TransactionStatus.SUCCESS);
                            financialTransactionMenu(user);
                        } else {
                            double amountWithFee = amount + NormalTransaction.UNDER10;
                            bankAccountService.updateBankAccountBalance((bankAccountBySenderCardNumber.getBalance() - amountWithFee), bankAccountBySenderCardNumber.getAccountNumber());
                            bankAccountService.updateBankAccountBalance((bankAccountByRecieverCardNumber.getBalance() + amount), bankAccountByRecieverCardNumber.getAccountNumber());
                            transactionServiceImpl.updateStatusEnum(TransactionStatus.SUCCESS);
                            financialTransactionMenu(user);
                        }
                    }
                }
            }
        } else {
            System.out.println("card number is wrong");
            financialTransactionMenu(user);
        }
    }


    private void cardMenu(User user) {
        System.out.println("1.register card:");
        System.out.println("2.delete card:");
        System.out.println("3.show card with card number:");
        System.out.println("4.show all card from specific bank:");
        System.out.println("5.show all cards");
        System.out.println("6.back to login menu");
        System.out.println("7.Exit");
        int choice = sc.nextInt();
        cardMenuAction(choice, user);
    }

    private void cardMenuAction(int choice, User user) {
        switch (choice) {
            case 1:
                registerCard(user);
                break;
            case 2:
                deleteCardByCardNumber(user);
                break;
            case 3:
                showCardByCardNumber(user);
                break;
            case 4:
                showAllCardOfSpecificBank(user);
                break;
            case 5:
                showAllCard(user);
                break;
            case 6:
                Menu.loginMenu = true;
                Menu.cardMenu = false;
                break;
            case 7:
                Menu.mainMenu = false;
                Menu.loginMenu = false;
                Menu.cardMenu = false;
                break;

        }
    }

    private void showAllCard(User user) {
        List<Card> cards = new ArrayList<>();
        for (int i = 0; i < 10000; i++) {
            if (cardServiceImpl.findById(i) != null) {
                if (cardServiceImpl.findById(i).getBankAccount().getUser().equals(user)) {
                    cards.add(cardServiceImpl.findById(i));
                }
            } else {
                break;
            }
        }
        System.out.println(cards);
        cardMenu(user);
    }


    private void showAllCardOfSpecificBank(User user) {
        List<Card> cards = new ArrayList<>();
        System.out.println("Enter bank name: ");
        String name = sc.next();
        for (int i = 0; i < 10000; i++) {
            if (cardServiceImpl.findById(i) != null) {
                if (cardServiceImpl.findById(i).getBankAccount().getBank().getBankName().equals(name) &&
                    cardServiceImpl.findById(i).getBankAccount().getUser().equals(user)) {
                    cards.add(cardServiceImpl.findById(i));
                }
            } else {
                break;
            }
        }
        System.out.println(cards);
        cardMenu(user);
    }

    private void showCardByCardNumber(User user) {
        System.out.println("Enter your card number: ");
        String cardNumber = sc.next();
        if (cardServiceImpl.alreadyExistCardNumber(cardNumber)) {
            System.out.println(cardServiceImpl.findCardByCardNumber(cardNumber));
            cardMenu(user);
        }
    }

    private void deleteCardByCardNumber(User user) {
        System.out.println("Enter your card number: ");
        String cardNumber = sc.nextLine();
        if (cardServiceImpl.alreadyExistCardNumber(cardNumber)) {
            cardServiceImpl.deleteById(cardServiceImpl.findCardByCardNumber(cardNumber).getId());
        }
    }

    private void registerCard(User user) {
        System.out.println("Enter your card number: ");
        String cardNumber = sc.nextLine();
        System.out.println("Enter your bank account number: ");
        String bankAccountNumber = sc.nextLine();
        if (bankAccountService.existBankAccountByAccountNumber(bankAccountNumber)) {
            if (cardServiceImpl.findCardByCardNumber(cardNumber) == null) {
                Card card = new Card(cardNumber, bankAccountService.findBankAccountByAccountNumber(bankAccountNumber));
                cardServiceImpl.create(card);
                cardMenu(user);
            } else {
                System.out.println("card already exists for this bank account!");
                cardMenu(user);
            }
        } else {
            System.out.println("try with different bank account number!");
            cardMenuAction(1, user);
        }
    }


}
