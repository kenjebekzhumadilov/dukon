public class Electronics extends Product{

    private int warrantyMonths;
    private String brand;

    public Electronics(int id, String name, double price, int quantity, int warrantyMonths, String brand) {
        super(id, name, price, quantity);
        this.warrantyMonths = warrantyMonths;
        this.brand = brand;
    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }

    public void setWarrantyMonths(int warrantyMonths) {
        this.warrantyMonths = warrantyMonths;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("warrantyMonths:"+warrantyMonths);
        System.out.println("brand:"+brand);
    }

    @Override
    public String toString() {
        return "Electronics{" +
                "warrantyMonths=" + warrantyMonths +
                ", brand='" + brand + '\'' +
                '}';
    }
}
