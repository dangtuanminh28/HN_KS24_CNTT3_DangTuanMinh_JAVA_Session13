//import java.util.Scanner;
//
//public class Bai6 {
//    public static void displayMenu() {
//        System.out.println("\n--- Chương Trình Quản Lý Đơn Thuốc ---");
//        System.out.println("1. Thêm thuốc vào đơn");
//        System.out.println("2. Điều chỉnh số lượng thuốc");
//        System.out.println("3. Xóa thuốc khỏi đơn");
//        System.out.println("4. In hóa đơn");
//        System.out.println("5. Tìm thuốc giá rẻ");
//        System.out.println("6. Thoát");
//    }
//
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        int choice;
//
//        while (true) {
//            displayMenu();
//            System.out.print("Chọn chức năng: ");
//            choice = scanner.nextInt();
//            scanner.nextLine();
//
//            switch (choice) {
//                case 1:
//                    System.out.print("Nhập mã thuốc: ");
//                    String drugId = scanner.nextLine();
//                    System.out.print("Nhập tên thuốc: ");
//                    String drugName = scanner.nextLine();
//                    System.out.print("Nhập đơn giá: ");
//                    double unitPrice = scanner.nextDouble();
//                    System.out.print("Nhập số lượng: ");
//                    int quantity = scanner.nextInt();
//                    addMedicine(drugId, drugName, unitPrice, quantity);
//                    break;
//                case 2:
//                    System.out.print("Nhập mã thuốc: ");
//                    drugId = scanner.nextLine();
//                    System.out.print("Nhập số lượng mới: ");
//                    quantity = scanner.nextInt();
//                    adjustQuantity(drugId, quantity);
//                    break;
//                case 3:
//                    System.out.print("Nhập mã thuốc cần xóa: ");
//                    drugId = scanner.nextLine();
//                    removeMedicine(drugId);
//                    break;
//                case 4:
//                    printInvoice();
//                    break;
//                case 5:
//                    findCheapMedicines();
//                    break;
//                case 6:
//                    System.out.println("Thoát chương trình.");
//                    scanner.close();
//                    return;
//                default:
//                    System.out.println("Lựa chọn không hợp lệ, vui lòng thử lại.");
//            }
//        }
//    }
//}
//}
