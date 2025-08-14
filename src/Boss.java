         public  class Boss {

    private String shop;
    private String car;

    public Boss(String shop, String car) {
        this.shop  = shop;
        this.car = car;
    }
      public Boss(){

      }


    public void printInfo() {
        System.out.println("Shop:" + shop);
        System.out.println("Car :" + car);
    }

    public String getShop() {
        return shop;
    }

    public String getCar() {
        return car;
    }
}