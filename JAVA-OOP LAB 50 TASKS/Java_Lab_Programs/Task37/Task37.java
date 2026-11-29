final class Money {
    private final int amount;
    private final String currency;

    Money(int amount, String currency) {
        this.amount = amount;
        this.currency = currency;
    }

    int getAmount() {
        return amount;
    }

    Money add(Money other) {
        return new Money(this.amount + other.amount, this.currency);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Money)) return false;
        Money m = (Money) o;
        return amount == m.amount && currency.equals(m.currency);
    }

    @Override
    public int hashCode() {
        return 31 * amount + currency.hashCode();
    }

    @Override
    public String toString() {
        return amount + " " + currency;
    }
}

public class Task37 {
    public static void main(String[] args) {
        Money a = new Money(100, "USD");
        Money b = new Money(50, "USD");
        Money c = a.add(b);
        System.out.println("a = " + a + ", c = " + c);
        Money x = new Money(150, "USD");
        System.out.println("c == x : " + (c == x));
        System.out.println("c.equals(x) : " + c.equals(x));
        System.out.println("Same hashCode: " + (c.hashCode() == x.hashCode()));
    }
}
