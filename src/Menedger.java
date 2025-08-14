public class Menedger extends Boss {
    private String walk;
    private int salary;

    public Menedger(String shop, String car, String walk, int salary ) {
        super(shop, car);
        this.walk = walk;
        this.salary = salary;
    }

    public void MenedgerInfo() {
        super.printInfo();
        System.out.println("Walk :" + walk);
        System.out.println("Salary :" + salary);
    }

    public String getWalk () {
        return walk;
    }

    public int getSalary () {
        return salary;
    }
}
