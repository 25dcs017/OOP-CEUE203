
package club.app;

import club.model.*;

public class Main {

    public static void main(String[] args) {

        // Step 1: Create memberships

        Membership[] members = new Membership[4];

        members[0] = new BasicMembership("Asha", 3);
        members[1] = new BasicMembership("Ravi");
        members[2] = new PremiumMembership("Meera", 6);
        members[3] = new PremiumMembership("Karan", 12);

        for (Membership m : members) {
            System.out.println("Created: " + m.receipt());
            System.out.println();
        }

        // Step 2: Invalid membership

        try {
            BasicMembership tina =
                    new BasicMembership("Tina", 0);
        }
        catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
            System.out.println();
        }

        // Step 3: Freeze requests

        int[] freezeDays = {20, 15, 30, 10};
        int[] index = {2, 2, 3, 0};

        for (int i = 0; i < 4; i++) {

            Membership member = members[index[i]];

            if (member instanceof Freezable) {

                Freezable f = (Freezable) member;

                try {
                    f.freeze(freezeDays[i]);

                    System.out.println(
                        member.getName() + ": frozen "
                        + f.getFrozenDays() + " day(s)"
                    );

                    System.out.println();
                }
                catch (FreezeLimitException e) {

                    System.out.println(
                        member.getName() + ": " + e.getMessage()
                    );

                    System.out.println();
                }
            }
            else {

                System.out.println(
                    member.getName()
                    + ": freezing not available for "
                    + member.type()
                );

                System.out.println();
            }
        }

        // Step 4: Summary

        double total = 0;

        for (Membership m : members) {
            total += m.totalFee();
        }

        System.out.println(
            "Memberships created: " + Membership.getCreated()
        );

        System.out.println();

        System.out.printf("Total fees: Rs. %.2f%n", total);
    }
}
