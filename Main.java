import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        products.add(new Product("Laptop", 1500.0));
        products.add(new Product("Bút bi", 5.0));
        products.add(new Product("Tai nghe", 250.0));
        products.add(new Product("Gôm", 2.0));

        ProductProcessor processor = new ProductProcessorImpl();

        if (processor.hasExpensiveProduct(products)) {
            System.out.println("Có sản phẩm đắt tiền (giá > 100):");
            products.stream()
                    .filter(p -> p.getPrice() > 100)
                    .forEach(System.out::println);
        } else {
            System.out.println("Không có sản phẩm đắt tiền");
        }

        double total = processor.calculateTotalValue(products);
        System.out.println("\nTổng giá trị sản phẩm: " + total);

        System.out.println();
        ProductProcessor.printProductList(products);
    }
}