package Day8Task.Set3Java;


abstract class Product{
    int product_id;
    String product_name;
    double price;

    Product(int product_id,String product_name,double price){
        this.product_id = product_id;
        this.product_name = product_name;
        this.price = price;
    }

    abstract double calculateDiscount();
}

class Electronics extends Product{

    public Electronics(int product_id,String product_name,double price) {
        super(product_id, product_name, price);
    }

    @Override 
    double calculateDiscount(){
        return price * 10 /100;
    }

    void displayDetails(){

        double discount = calculateDiscount();
        double finalprice = price - discount;


        System.out.println("Product ID:" + product_id);
        System.out.println("Product Name:" + product_name);
        System.out.println("Product Price:" + price);
        System.out.println("Final price:" + finalprice);
    }

}

public class Products {
    public static void main(String[] args) {
        Electronics e1 = new Electronics(101, "Mobile", 140000);

        e1.displayDetails();
    }
}
