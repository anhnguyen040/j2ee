package com.example.demo.Service;

import com.example.demo.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

	// Sửa: Dùng new ArrayList<>(...) bọc bên ngoài để danh sách có thể thêm/xóa
	private List<Book> books = new ArrayList<>(new ArrayList<>(List.of(
	        new Book(1, "Lập trình Java", "Nguyễn Văn A"),
	        new Book(2, "Spring Boot", "Trần Văn B"),
	        new Book(3, "Microservices", "Lê Văn C")
	)));

    // Lấy tất cả sách
    public List<Book> getAllBooks() {
        return books;
    }

    // Lấy sách theo ID
    public Book getBookById(int id) {
        return books.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // 1. Thêm sách mới (Add/Post)
    public void addBook(Book book) {
        books.add(book);
    }

    // 2. Cập nhật thông tin sách (Update/Put)
    public void updateBook(int id, Book updatedBook) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == id) {
                books.set(i, updatedBook);
                return;
            }
        }
    }

    // 3. Xóa sách theo ID (Delete)
    public void deleteBook(int id) {
        books.removeIf(book -> book.getId() == id);
    }
}