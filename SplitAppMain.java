package empty;

import java.util.Arrays;

public class SplitAppMain {
    public static void main(String[] args) {
        Member m1 = new Member(1, "Alice", "a@mail.com", 1000);
        Member m2 = new Member(2, "Bob", "b@mail.com", 1000);
        Member m3 = new Member(3, "Charlie", "c@mail.com", 1000);

        Group g = new Group(1, "Trip");
        g.addMember(m1);
        g.addMember(m2);
        g.addMember(m3);

        g.addExpense(new EqualSplit(1, m1, 300, "Food"));
        g.addExpense(new PercentSplit(2, m2, 300, "Hotel", Arrays.asList(50.0, 30.0, 20.0)));
        g.addExpense(new ExactSplit(3, m3, 300, "Taxi", Arrays.asList(100.0, 100.0, 100.0)));

        SplitService service = new SplitService();
        service.computeBalances(g);
        service.showBalances();
        service.settle();
    }
}
