import java.util.*;
import java.util.stream.*;

public class ProductManager {
    private ArrayList<Product> products = new ArrayList<>();

    public void addProduct(Product product) throws InvalidProductException {
        boolean exists = products.stream().anyMatch(p -> p.getId() == product.getId());
        if (exists) {
            throw new InvalidProductException("ID đã tồn tại!");
        }
        products.add(product);
    }

    public void displayProducts() {
        System.out.printf("%-5s %-15s %-10s %-10s %-15s\n",
                "ID", "Name", "Price", "Quantity", "Category");
        products.forEach(p ->
                System.out.printf("%-5d %-15s %-10.2f %-10d %-15s\n",
                        p.getId(),
                        p.getName(),
                        p.getPrice(),
                        p.getQuantity(),
                        p.getCategory())
        );
    }

    public void updateQuantity(int id, int newQuantity) throws InvalidProductException {
        Optional<Product> optionalProduct = products.stream().filter(p -> p.getId() == id).findFirst();
        Product product = optionalProduct.orElseThrow(
                () -> new InvalidProductException("Không tìm thấy sản phẩm!"));
        product.setQuantity(newQuantity);
    }

    public void removeOutOfStock() {
        products.removeIf(p -> p.getQuantity() == 0);
    }
}