//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Boss boss = new Boss("Amanat", "BMW");
        Menedger menedger = new Menedger("Bye", "audi", "sunday", 35000);
        User user = new User("Roza", "kia", "rose", 2300);
        System.out.println("----------------Boss------------");
        boss.printInfo();
        System.out.println("________________Menedger_________");
        menedger.MenedgerInfo();
        System.out.println("__________________User____________");
        user.printUserInfo();


    }
}
//        Person person = new Person("Samat: ", "Father: ");
//        Programmer programmer = new Programmer("Azamat:", "Son:", "Programmer:");
//        Dancer dancer = new Dancer("Aiana", "Doch", "Shoola", "Brek");
//        Singer singer = new Singer("Bek", "Bnyk", "Biz", "Lalala", "Komyz");
//        System.out.println("-----------------Person---------------");
//        person.printinfo();
//        System.out.println("----------------Programmer------------");
//        programmer.printPersoninfo();
//        System.out.println("-----------------Dancer---------------");
//        dancer.printDancerInfo();
//        System.out.println("------------------Singer--------------");
//        singer.printSingerInfo();
//    }
//}