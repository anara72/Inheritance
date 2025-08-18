public class Archer extends Spartans {
    private String weapon;
    private int age;


    public Archer(String name, int count, String weapon, int age) {
        super(name, count);
        this.weapon = weapon;
        this.age = age;
    }

    public String getWeapon() {
        return weapon;
    }

    public void setWeapon(String weapon) {
        this.weapon = weapon;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
    public void learning(){
        System.out.println("archer is lerning");
    }

    @Override
    public String toString() {
        return super.toString() + "\n" + "Weapon: " + weapon + "\n" +
                "Age: " + age;
    }
}