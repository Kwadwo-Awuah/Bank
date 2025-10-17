public class TestBankAccount {
    public static void main(String[] args) {
        BankAccount savingacc1 = new BankAccount(Accounttype.SAVINGS,"S001");

        System.out.println("Savings account ID" + savingacc1.getAcctID());
        System.out.println("Savings account ID" + savingacc1.getBalance());
        System.out.println("Savings account balance" + savingacc1.getAccType());
        System.out.println("Savings account balance" + savingacc1.getMinBalance());

        savingacc1.deposit(500);

        savingacc1.withdraw(20);
        savingacc1.performMonthlyMaintenance();







    }
}
