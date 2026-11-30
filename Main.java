package Day8Task.Set3Java;

class Product{
    int product_id;
    String product_name;
    double price;

    public Product(int product_id,String product_name,double price){
        this.product_id = product_id;
        this.product_name = product_name;
        this.price = price;
    }

    public int getProduct_id() {
        return product_id;
    }

    public void setProduct_id(int product_id) {
        this.product_id = product_id;
    }

    public String getProduct_name() {
        return product_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    void displayDetails(){
        System.out.println("Product ID:" + product_id);
        System.out.println("Product Name:" + product_name);
        System.out.println("Product Price:" + price);
    }

}

public class Main {
    public static void main(String[] args) {
        Product p1 = new Product(101, "Mobile", 140000);

        p1.displayDetails();
    }

}
