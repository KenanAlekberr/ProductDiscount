import ProductStoreBusiness.Discount;
import ProductStoreBusiness.Product;
import ProductStoreBusiness.Store;

public class Main {
    public static void main(String[] args) {
        Discount discount = new Discount();
        discount.setPercentage(30);
        discount.setCode("15");

        Product product = new Product();
        product.setName("Lays");
        product.setPrice(2.8);
        product.setDiscount(discount);

        Store store = new Store();
        store.setName("Hiper Bravo");
        store.addProduct(product);
        store.printProducts();
    }
}