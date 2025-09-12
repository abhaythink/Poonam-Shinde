package thinkitive.Pagination.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import thinkitive.Pagination.Entity.Book;
import thinkitive.Pagination.Repository.BookRepository;

import java.util.*;

@Service
public class BookService {
    @Autowired
    BookRepository bresp;

    public String save(Book b) {
        bresp.save(b);
        return "Record saved successfully___";
    }

    public String savelist(List<Book> blist) {
        bresp.saveAll(blist);
        return "List added successfully___";
    }

    public Page<Book> findall(int index, int size, String col, String order) {
        Sort sort = order.equalsIgnoreCase("asc") ? Sort.by(col).ascending() : Sort.by(col).descending();
        Pageable pageable = PageRequest.of(index, size, sort);
        return bresp.findAll(pageable);
    }

    public Page<Book> findAllByPrizeLessThan(int index, int size, double prize, String col, String order) {
        Sort sort = order.equalsIgnoreCase("asc") ? Sort.by(col).ascending() : Sort.by(col).descending();
        Pageable pageable = PageRequest.of(index, size, sort);
        return bresp.findAllByPrizeLessThan(prize, pageable);
    }
}
