public class Person {
    private String name;
    private String designation;

    public Person(String name, String designation) {
        this.name = name;
        this.designation = designation;
    }

    public Person() {
    }

    public void printinfo() {
        System.out.println("Name :" + name);
        System.out.println("Designation :" + designation);
    }

    public String getName() {
        return name;
    }

    public String getDesignation() {
        return designation;
    }


    public void walk() {
        System.out.println("person is walking");
    }

    public void learn() {
        System.out.println("person is learning");
    }

    public void eat() {
        System.out.println("person is eating");
    }

}


