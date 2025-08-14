public class Singer extends Person {
    private String bandName;
    private String singing;
    private String playGitar;

    public Singer(String name, String designation, String bandName, String singing, String playGitar) {
        super(name, designation);

        this.bandName = bandName;
        this.singing = singing;
        this.playGitar = playGitar;

    }

    public void printSingerInfo() {
        super.printinfo();
        System.out.println("BanName :" + bandName);
        System.out.println("Singing : " + singing);
        System.out.println("PlayGitar:" + playGitar);

    }

    public String getBandName() {
        return bandName;
    }

    public String getSinging() {
        return singing;
    }

    public String getPlayGitar() {
        return playGitar;
    }



    public void learn() {
        System.out.println("dancer is learning");
    }



    public void walk() {
        System.out.println("dancer is walking");
    }

    @Override
    public void eat() {
        System.out.println("dancer is eating");
    }

    public void Singer() {
        System.out.println("singer is singer");
    }

    @Override
    public String toString() {
        return "Singer{" +
                "bandName='" + bandName + '\'' +
                '}';
    }
}

