package ProductStoreBusiness;

public class Product {
    private String name;
    private double price;
    private Discount discount;

    public String getName() {
        return name;
    }

    public double getFinalPrice() {
        if (discount != null)
            price = price * discount.getPercentage() / 100;
        else System.out.println("Final Price: " + price + "AZN");

        return price;
    }

    public void setName(String name) {
        if (name.length() >= 2 && name.length() <= 30)
            this.name = name;
        else System.out.println("Product name must be between 2 and 25 characters!");
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price > 0)
            this.price = price;
        else if (price == 0)
            System.out.println("100% discount");
        else System.out.println("Invalid price");
    }

    public Discount getDiscount() {
        return discount;
    }

    public void setDiscount(Discount discount) {
        if (discount != null)
            this.discount = discount;
        else System.out.println("Discount cannot be null!");
    }

    @Override
    public String toString() {
        return "Product{" + "name='" + name + '\'' + ", price=" + price + ", discount=" + discount + '}';
    }
}