import java.util.Arrays;

public class Store {
    private String storeName;
    private Product[] products = new Product[5];
    private int count;

    public Store(String storeName, int count) {
        this.storeName = storeName;
        this.products = products;
        this.count = count;
    }

//    public void addProduct(Product product) {
//        products[count++] = product;
        public void addProduct(Product product) {
            int length = this.products.length;
            for (int i = 0; i < length; i++) {
                if (this.products[i] == null) {
                    this.products[i] = product;
                    return;
                }
            }
            Product[] newProducts =
                    Arrays.copyOf(this.products, length + 1);
            newProducts[length] = product;
            this.products = newProducts;

        }

    public void printAllProducts() {
        for (int i = 0; i < count; i++) {
            products[i].printInfo();
        }
    }
    public Product findProductById(int id) {

        for (int i = 0; i < count; i++) {
            if (products[i].getId() == id) {
                return products[i];
            }
        }
        return null;
    }
    public Product findProductByName(String name) {

        for (int i = 0; i < count; i++) {
            if (products[i].getName().equalsIgnoreCase(name)) {
                return products[i];
            }
        }
        return null;
    }
    public void updateProductPrice(int id, double newPrice) {

        Product pro = findProductById(id);

        if (pro != null) {
            pro.setPrice(newPrice);
        }
    }
    public void updateProductQuantity(int id, int quantity) {

        Product pro = findProductById(id);

        if (pro != null) {
            pro.setQuantity(quantity);
        }
    }
    public void deleteProduct(int id) {

        for (int i = 0; i < count; i++) {

            if (products[i].getId() == id) {

                for (int j = i; j < count - 1; j++) {
                    products[j] = products[j + 1];
                }

                products[count - 1] = null;
                count--;
                break;
            }
        }
    }
    public Product findMostExpensiveProduct() {

        Product max = products[0];

        for (int i = 1; i < count; i++) {

            if (products[i].getPrice() > max.getPrice()) {
                max = products[i];
            }
        }
        return max;
    }
    public Product findCheapestProduct() {

        Product min = products[0];

        for (int i = 1; i < count; i++) {

            if (products[i].getPrice() < min.getPrice()) {
                min = products[i];
            }
        }

        return min;
    }
    public double calculateTotalInventoryValue() {

        double summ = 0;

        for (int i = 0; i < count; i++) {

            summ += products[i].getPrice()
                    * products[i].getQuantity();
        }

        return summ;
    }

    public boolean isProductAvailable(int id) {

        Product pro = findProductById(id);

        return pro != null && pro.getQuantity() > 0;
    }
}

