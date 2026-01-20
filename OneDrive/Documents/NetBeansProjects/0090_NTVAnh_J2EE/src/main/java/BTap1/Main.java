/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BTap1;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Book> listBook = new ArrayList<>();
        Scanner x = new Scanner(System.in);
        int chon = 0;

        String menu = """
                ========= CHƯƠNG TRÌNH QUẢN LÝ SÁCH =========
                1. Thêm 1 cuốn sách
                2. Xóa 1 cuốn sách (theo ID)
                3. Thay đổi cuốn sách (theo ID)
                4. Xuất thông tin tất cả sách
                5. Tìm sách có tựa đề chứa "Lap trinh"
                6. Lấy tối đa K cuốn sách có giá <= P
                7. Tìm sách theo danh sách tác giả
                0. Thoát
                Chọn chức năng:""";

        do {
            System.out.print(menu);
            chon = x.nextInt();

            switch (chon) {
                case 1 -> {
                    Book newBook = new Book();
                    newBook.input();
                    listBook.add(newBook);
                }
                case 2 -> {
                    System.out.print("Nhập mã sách cần xóa: ");
                    int bookId = x.nextInt();
                    listBook.removeIf(p -> p.getId() == bookId);
                    System.out.println("Đã xóa thành công!");
                }
                case 3 -> {
                    System.out.print("Nhập mã sách cần điều chỉnh: ");
                    int bookId = x.nextInt();
                    listBook.stream()
                            .filter(p -> p.getId() == bookId)
                            .findFirst()
                            .ifPresentOrElse(
                                p -> { p.input(); System.out.println("Cập nhật thành công!"); },
                                () -> System.out.println("Không tìm thấy mã sách!")
                            );
                }
                case 4 -> {
                    System.out.println("\n--- Danh sách sách ---");
                    listBook.forEach(Book::output);
                }
                case 5 -> {
                    System.out.println("\n--- Kết quả tìm kiếm 'Lap trinh' ---");
                    listBook.stream()
                            .filter(u -> u.getTitle().toLowerCase().contains("lap trinh"))
                            .forEach(Book::output);
                }
                case 6 -> {
                    System.out.print("Nhập số lượng K: ");
                    int k = x.nextInt();
                    System.out.print("Nhập mức giá tối đa P: ");
                    long p = x.nextLong();
                    listBook.stream()
                            .filter(b -> b.getPrice() <= p)
                            .limit(k)
                            .forEach(Book::output);
                }
                case 7 -> {
                    x.nextLine(); // Clear buffer
                    System.out.print("Nhập danh sách tác giả (cách nhau bởi dấu phẩy): ");
                    String inputAuthors = x.nextLine();
                    Set<String> authorSet = Arrays.stream(inputAuthors.split(","))
                                                 .map(String::trim)
                                                 .collect(Collectors.toSet());
                    
                    listBook.stream()
                            .filter(b -> authorSet.contains(b.getAuthor()))
                            .forEach(Book::output);
                }
                case 0 -> System.out.println("Tạm biệt!");
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (chon != 0);
    }
}