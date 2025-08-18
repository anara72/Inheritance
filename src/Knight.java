public class Knight extends Spartans {
    private int height;
    private int weight;

    public Knight(String name, int count, int height, int weight) {
        super(name, count);
        this.height = height;
        this.weight = weight;
    }

    public void printKnightInfo() {
        System.out.println("Height :" + height);
        System.out.println("Weight :" + weight);

    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public void drink() {
        System.out.println("knight is drink");
    }

    @Override
    public String toString() {
        return super.toString()  +"\n" + "height :" + height +
                "\n" + " weight :" + weight ;
    }
}