package ProductStoreBusiness;

import java.util.Arrays;

public class Store {
    private String name;
    private Product[] products;
    int count;

    public Store() {
        products = new Product[5];
        count = 0;
    }

    public void addProduct(Product product) {
        if (count < products.length) {
            products[count] = product;
            count++;
        }
    }

    public void printProducts() {
        for (int i = 0; i < count; i++) {
            System.out.println("Store name: " + name + "\n");
            System.out.println("Product name: " + products[i].getName());
            System.out.println("Product discount: " + products[i].getDiscount());
            System.out.println("Old price: " + products[i].getPrice() + "AZN\n");
            System.out.println("Final price: " + products[i].getFinalPrice() + "AZN");
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name.length() >= 2)
            this.name = name;
        else System.out.println("Store name is too short!");
    }

    public Product[] getProducts() {
        return products;
    }

    public void setProducts(Product[] products) {
        this.products = products;
    }

    @Override
    public String toString() {
        return "Store{" + "name='" + name + '\'' + ", products=" + Arrays.toString(products) + ", count=" + count + '}';
    }
}