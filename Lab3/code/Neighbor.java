package Lab3.code;

public class Neighbor extends Thread {
    private Flags flags;
    private boolean greedy;

    public Neighbor(Flags flags, boolean greedy) {
        this.flags = flags;
        this.greedy = greedy;
    }

    public void run() {
        while (true) {
            try {
                String name = Thread.currentThread().getName();
                System.out.println("try again, my name is: " + name);

                if (greedy) {
                    flags.set_true(name);                    // raise flag immediately
                    Thread.sleep((int)(200*Math.random()));
                } else {
                    Thread.sleep((int)(200*Math.random()));
                    flags.set_true(name);
                }

                if (!flags.query_flag(name)) {
                    System.out.println(name + " enter");
                    Thread.sleep(400);
                    System.out.println(name + " exits");
                }
                Thread.sleep((int)(200*Math.random()));
                flags.set_false(name);
            }
            catch (InterruptedException e) {};
        }
    }
}