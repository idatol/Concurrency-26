package Lab3.code;

public class Field {
    public static void main(String args[]) {
        boolean greedy = args.length > 0 && args[0].equals("greedy");

        Flags flags = new Flags();
        Thread a = new Neighbor(flags, greedy);
        a.setName("alice");
        Thread b = new Neighbor(flags, greedy);
        b.setName("bob");

        a.start();
        b.start();
    }
}