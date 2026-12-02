
package club.model;

public class PremiumMembership extends Membership
        implements Freezable {

    private int frozenDays = 0;

    // Constructor with name and months
    public PremiumMembership(String name, int months) {
        super(name, months);
    }

    // Constructor with name only
    public PremiumMembership(String name) {
        super(name);
    }

    @Override
    public String type() {
        return "PREMIUM";
    }

    @Override
    protected double monthlyFee() {
        return 2500;
    }

    // Apply 10% discount for 6 or more months
    @Override
    public double totalFee() {

        double total = super.totalFee();

        if (months >= 6) {
            total = total - (total * 0.10);
        }

        return total;
    }

    // Freeze membership
    @Override
    public void freeze(int days) throws FreezeLimitException {

        int daysLeft = MAX_FREEZE_DAYS - frozenDays;

        if (frozenDays + days > MAX_FREEZE_DAYS) {
            throw new FreezeLimitException(daysLeft);
        }

        frozenDays += days;
    }

    @Override
    public int getFrozenDays() {
        return frozenDays;
    }
}
