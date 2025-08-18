public class Philosopher extends Spartans {
    private String smart;
    private String reads;

    public Philosopher(String name, int count, String smart, String reads) {
        super(name, count);
        this.smart = smart;
        this.reads = reads;
    }

    public void printPhilosopherInfo() {
        System.out.println("Smart:" + smart);
        System.out.println("Reads:" + reads);
    }

    public String getSmart() {
        return smart;
    }

    public void setSmart(String smart) {
        this.smart = smart;
    }

    public String getReads() {
        return reads;
    }

    public void setReads(String reads) {
        this.reads = reads;
    }

    public void drim() {
        System.out.println("philosopher is drims");
    }

    @Override
    public String toString() {
        return super.toString()
         +  "\n" +  "smart :" + smart
          +   "\n" +  " reads :" + reads;

    }
}

