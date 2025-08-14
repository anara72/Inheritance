public class Programmer extends Person {
    private String companyName;

    public Programmer() {
    }

    public Programmer(String name, String designation, String companyName) {
        super(name,designation);
        this.companyName = companyName;
    }

    public void printPersoninfo() {
        super.printinfo();
        System.out.println("CompanyName :" + companyName);
    }

    public String getCompanyName() {
        return companyName;
    }

    @Override
    public void walk() {
        System.out.println("programmer is walking");
    }

    @Override
    public void learn() {
        System.out.println("programmer is learning");
    }

    @Override
    public void eat() {
        System.out.println( "programmer is eating");
    }

    public void coding (){
        System.out.println("programmer is coding");
    }

    @Override
    public String toString() {
        return "Programmer{" +
                super.toString()+
                "companyName='" + companyName + '\'' +
                '}';
    }
}



