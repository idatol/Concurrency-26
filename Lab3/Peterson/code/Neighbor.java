public class Neighbor extends Thread {
    private Flags flags;
    private boolean greedy;

    public Neighbor(Flags flags, boolean greedy) {
        this.flags = flags;
        this.greedy = greedy;
    }

    public void run() {
        String name = Thread.currentThread().getName();
        while (true) {
            try {
                System.out.println("try again, my name is: " + name);

                // greedy neighbors raise the flag right away
                if (!greedy) Thread.sleep((int)(200*Math.random()));

                flags.set_true(name);
                flags.give_turn(name);

                // wait while the other one wants in and it's his turn
                while (flags.query_flag(name) && flags.is_other_turn(name)) {
                    Thread.sleep(10);
                }

                System.out.println(name + " enter");
                Thread.sleep(400);
                System.out.println(name + " exits");

                flags.set_false(name);
            }
            catch (InterruptedException e) {};
        }
    }
}
