class CurrentAccount extends BankAccount {

    public CurrentAccount(String acc, String name, double balance) {
        super(acc, name, balance);
    }

    public double calculateInterest() {
        return balance * 0.02;
    }
}