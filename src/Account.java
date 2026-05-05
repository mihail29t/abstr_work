public abstract class Account {
    protected long balance;

    // конструктор базового класса
    public Account(long initialBalance) {
        this.balance = initialBalance;
    }

    public abstract boolean add(long amount);
    public abstract boolean pay(long amount);
    public abstract long getBalance();

    public boolean transfer(Account account, long amount) {
        if (pay(amount)) {
            if (account.add(amount)) {
                return true;
            } else {
                // откат: возвращаем деньги на исходный счёт
                this.add(amount);
                return false;
            }
        }
        return false;
    }
}