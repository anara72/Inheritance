public class User extends Boss {


    private String flover;
    private int price;


    public User(String shop, String car, String flover, int price) {
        super(shop, car);
        this.flover = flover;
        this.price = price;
    }

    public void printUserInfo() {
        super.printInfo();
        System.out.println("Flover: " + flover);
        System.out.println("Price:" + price);
    }

    public String getFlover() {
        return flover;
    }

    public int getPrice() {
        return price;
    }
}