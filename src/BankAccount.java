public class BankAccount {
    public static final double current_min_balance= 50.0;
    public static final double savings_min_balance= 100.0;
    public static final double current_maintainance_fee = 10.0;
    public static final double savings_interest_rate = 10.0;




    private static final double CURRENT_ACC_MIN_BALANCE = 50.0;
    private static final double SAVINGS_ACC_MIN_BALANCE = 100.0;
    private Accounttype accType;
    private String acctID;
    private double balance;
    private int numWithdrawals;
    private boolean inTheRed;
    private double minBalance;
    private double interestRate;
    private double maintenanceFee;
    private int withdrawalLimit;

    public BankAccount(Accounttype accType, String acctID) {
        this.accType = accType;
        this.acctID = acctID;
        this.balance = 0.0;
        this.numWithdrawals = 0;

        if (accType == Accounttype.CURRENT){
            this.minBalance = current_min_balance;
            this.interestRate = 0.0;
            this.maintenanceFee =current_maintainance_fee;
            this.withdrawalLimit = -1;

        }else {
            this.minBalance = savings_min_balance;
            this.interestRate =  savings_interest_rate;
            this.maintenanceFee = 0.0;
            this.withdrawalLimit = 2;

        }
        this.inTheRed = (this.balance < this.minBalance);

    }
    public BankAccount(Accounttype accType, String acctID, double openingbalance) {
        this.accType = accType;
        this.acctID = acctID;
        this.balance = openingbalance;
        this.numWithdrawals = 0;

        if  (accType == Accounttype.CURRENT){
            this.minBalance = current_min_balance;
            this.interestRate = 0.0;
            this.maintenanceFee =current_maintainance_fee;
            this.withdrawalLimit = -1;

        }else {
            this.minBalance = savings_min_balance;
            this.interestRate =  savings_interest_rate;
            this.maintenanceFee =0.0;
            this.withdrawalLimit = 2;
        }
        this.inTheRed = (this.balance < this.minBalance);



    }
    public double getBalance() {
        return balance;
    }
    public Accounttype getAccType() {
        return accType;
    }
    public String getAcctID() {
        return acctID;
    }
    public double getMinBalance() {
        return minBalance;
    }
    public boolean withdraw(double amount ){
        if (inTheRed){
            System.out.println("Sorry, withdrawal could not be perfomed- Account is in the red");
            return false;
        }
        if (withdrawalLimit != -1 && numWithdrawals >= withdrawalLimit){
            System.out.println("Sorry, withdrawal could not be performed- Withdrawal Limit has been reached");
            return false;
        }
        if(balance -amount <minBalance){
            System.out.println("Sorry, withdrawal could not be perfomed - Insufficient Balance");
            return false;
        }

        balance -= amount;
        numWithdrawals++;
        System.out.println("Withdrawal was Successful. Amount Withdrawn: "+amount);

        inTheRed = (balance < minBalance);
        return true;


    }
    public void deposit(double amount){
        balance+= amount;
        System.out.println("Deposit successful.  Deposited:  "+amount);
        inTheRed = (balance < minBalance);
    }
    public void performMonthlyMaintenance(){
        double einterest = 0.0;
        if (interestRate > 0 ){
            einterest = balance *(interestRate / 12);
            balance += einterest;
        }
        balance -= maintenanceFee;
        numWithdrawals = 0;
        inTheRed = (balance < minBalance);

        System.out.println("Earned interest: "+ einterest);
        System.out.println("Maintenance fee is: "+ maintenanceFee);
        System.out.println("Updated balance: "+ balance);

        if(inTheRed){
            System.out.println("WARNING: This account is in the RED!");

        }






    }


}
