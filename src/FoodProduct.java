public class FoodProduct extends Product{
    private String expirationDate;
    private int calories;

    public FoodProduct(int id, String name, double price, int quantity, String expirationDate, int calories) {
        super(id, name, price, quantity);
        this.expirationDate = expirationDate;
        this.calories = calories;
    }

    public String getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(String expirationDate) {
        this.expirationDate = expirationDate;
    }

    public int getCalories() {
        return calories;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("expirationDate:"+expirationDate);
        System.out.println("calories:"+calories);
    }
}
