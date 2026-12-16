public class Main {
    public static void main(String[] args) {
        Product first = new Product("Sensor", 5000);
        Product second = new Product("Controller", 15000);
        Supplier supplier = new Supplier("Supply Company", "contact@example.com");
        Inventory firstStock = new Inventory(first, 20);
        Inventory secondStock = new Inventory(second, 8);

        first.setPrice(5500);

        first.displayInfo();
        second.displayInfo();
        supplier.displayInfo();
        firstStock.displayInfo();
        secondStock.displayInfo();

        if (first.getPrice() < second.getPrice()) {
            System.out.println(" The first product is cheaper than the second.");
        } else if (first.getPrice() > second.getPrice()) {
            System.out.println(" The first product is more expensive than the second.");
        } else {
            System.out.println(" The prices are equal.");
        }
    }
}

class Product {
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public void setName(String name) { this.name = name; }
    public void setPrice(double price) { this.price = price; }

    public void displayInfo() {
        System.out.println(" Product: " + name + ", price: " + price + " KZT");
    }
}

class Supplier {
    private String name;
    private String email;

    public Supplier(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }

    public void displayInfo() {
        System.out.println(" Supplier: " + name + ", email: " + email);
    }
}

class Inventory {
    private Product product;
    private int quantity;

    public Inventory(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public void setProduct(Product product) { this.product = product; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public void displayInfo() {
        System.out.println(" Stock: " + product.getName() + ",   quantity: " + quantity);
    }
}