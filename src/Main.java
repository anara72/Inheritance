//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Archer archer = new Archer("Luchnuk", 100, "Jaa", 25);
        System.out.println("---------------------Archer------------");
        System.out.println(archer);


        Knight knight = new Knight("Rit", 250, 180, 80);
        System.out.println("---------------------Knight--------------");
        System.out.println(knight );

        Rider rider = new Rider("Baskit", 200, "Kychty", "Cumbatu");
        System.out.println("----------------------Rider---------------");
        System.out.println(rider );

        Philosopher philosopher = new Philosopher("Philosop", 15, "Akilduu", "Kiteb");
        System.out.println("-----------------------Philsopher----------");
        System.out.println(philosopher );


    }}

//        Boss boss = new Boss("Amanat", "BMW");
//        Menedger menedger = new Menedger("Bye", "audi", "sunday", 35000);
//        User user = new User("Roza", "kia", "rose", 2300);
//        System.out.println("----------------Boss------------");
//        boss.printInfo();
//        System.out.println("________________Menedger_________");
//        menedger.MenedgerInfo();
//        System.out.println("__________________User____________");
//        user.printUserInfo();
//
//
//    }
//}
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