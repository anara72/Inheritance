public class Rider extends Spartans {
    private String brave;
    private String strong;

    public Rider(String name, int count, String brave, String strong) {
        super(name, count);
        this.brave = brave;
        this.strong = strong;
    }
     public void printRiderInfo(){
         System.out.println("Brave :" + brave);
         System.out.println("Strong:" + strong);
     }

    public String getBrave() {
        return brave;
    }

    public void setBrave(String brave) {
        this.brave = brave;
    }

    public String getStrong() {
        return strong;
    }

    public void setStrong(String strong) {
        this.strong = strong;
    }
     public void ead(){
         System.out.println(" rider is eading");
     }
    @Override
    public String toString() {
        return super.toString ()
              + "\n" + "brave : " + brave + '\'' +
                "\n"  +   " strong: " + strong ;

    }}