// Q5. Product Pair - Product ID and Product Price using two type parameters
public class Q05_ProductPair {

    static class Product<T, U> {
        private T productId;
        private U price;

        Product(T productId, U price) {
            this.productId = productId;
            this.price = price;
        }

        void display() {
            System.out.println("Product ID: " + productId + " | Price: " + price);
        }
    }

    public static void main(String[] args) {
        Product<Integer, Double> p1 = new Product<>(1, 49999.99);
        Product<Integer, Double> p2 = new Product<>(2, 1299.50);
        Product<String, Double> p3 = new Product<>("P-103", 799.0);

        p1.display();
        p2.display();
        p3.display();
    }
}
