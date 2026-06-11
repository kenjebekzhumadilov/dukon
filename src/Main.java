//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Store store = new Store("Dordoi",10);
        Electronics electronics1 = new Electronics
                (10,"Mac",50000,1,5,"Apple");
        Electronics electronics2 = new Electronics
                (20,"TV",100000,1,5,"LG");
        Electronics electronics3 = new Electronics
                (30,"Apple x",6000,2,1,"Apple");
        FoodProduct foodProduct1 = new FoodProduct
                (40,"Нан",20,2,"12.07.26",50);
        FoodProduct foodProduct2 = new FoodProduct
                (50,"Чай",60,2,"12.06.26",100);
        FoodProduct foodProduct3 = new FoodProduct
                (60,"Май",100,1,"12.06.26",90);

        System.out.println("кошот: ");
        store.addProduct(electronics1);
        store.addProduct(electronics2);
        store.addProduct(electronics3);
        store.addProduct(foodProduct1);
        store.addProduct(foodProduct2);
        store.addProduct(foodProduct3);

        System.out.println("Жаңы товар кошот.");
        store.printAllProducts();

        System.out.println("Товардын баасын өзгөртөт.");
        store.updateProductPrice(10,60000);

        System.out.println("Товардын санын өзгөртөт.");
        store.updateProductQuantity(20,3);

        System.out.println("Эң кымбат товар");
        store.findMostExpensiveProduct();

        System.out.println("Эң арзан товар");
        store.findCheapestProduct();

        System.out.println("Жалпы баа");
        store.calculateTotalInventoryValue();

        System.out.println("Товарды өчүрөт.");
        store.deleteProduct(60);

        System.out.println("ID боюнча товар табат.");
        store.findProductById(10);

        System.out.println("Аталышы боюнча товар табат.");
        store.findProductByName("Нан");

        System.out.println("Товардын бар-жогун текшерүү");
        store.isProductAvailable(20);
    }
}