import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductManager manager = new ProductManager();
        do {
            System.out.println("""
                    ========= PRODUCT MANAGEMENT SYSTEM =========
                    1. Thêm sản phẩm mới
                    2. Hiển thị danh sách sản phẩm
                    3. Cập nhật số lượng theo ID
                    4. Xóa sản phẩm đã hết hàng
                    5. Thoát chương trình
                    =============================================
                    Lựa chọn của bạn:
                    """);
            int choice = sc.nextInt();
            sc.nextLine();
            try {
                switch (choice){
                    case 1:
                        System.out.println("Nhập Id: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.println("Nhập tên sản phẩm: ");
                        String name = sc.nextLine();

                        System.out.println("Nhập giá: ");
                        double price = sc.nextDouble();

                        System.out.println("Nhập số lượng: ");
                        int quantity = sc.nextInt();
                        sc.nextLine();

                        System.out.println("Nhập danh mục: ");
                        String category = sc.nextLine();

                        Product p = new Product(category, id, name, price, quantity);
                        manager.addProduct(p);
                        System.out.println("Thêm thành công");
                        break;
                    case 2:
                        manager.displayProducts();
                        break;
                    case 3:
                        System.out.println("Nhập id sản phẩm cần cập nhật: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();

                        System.out.println("Nhập số lượng mới: ");
                        int newQuantity = sc.nextInt();
                        sc.nextLine();
                        manager.updateQuantity(updateId,newQuantity);
                        System.out.println("Cập nhật thành công");
                        break;
                    case 4:
                        manager.removeOutOfStock();
                        System.out.println("Đã xóa sản phẩm hết hàng");
                        break;
                    case 5:
                        System.out.println("Thoát chương trình");
                        return;
                    default:
                        System.out.println("Lựa chọn không hợp lệ");
                }
            } catch (InvalidProductException e) {
                System.out.println("Lỗi: "+ e.getMessage());
            }
        }while (true);
    }
}
