package thinkitive.Pagination.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import thinkitive.Pagination.Entity.Book;
import thinkitive.Pagination.Service.BookService;

import java.util.*;

@RestController
public class BookController {
    @Autowired
    BookService service;

    @PostMapping("/save")
    public String save(@RequestBody Book b) {
        return service.save(b);
    }

    @PostMapping("/savelist")
    public String saveall(@RequestBody List<Book> blist) {
        return service.savelist(blist);
    }

    @GetMapping("/findall")
    public Page<Book> findall(@RequestParam int index, @RequestParam int size, @RequestParam String col, @RequestParam String order) {
        return service.findall(index, size, col, order);
    }

    @GetMapping("/findbyprize")
    public Page<Book> findbyprize(@RequestParam int index,@RequestParam int size, @RequestParam double prize,@RequestParam String col, @RequestParam String order) {
        return service.findAllByPrizeLessThan(index,size,prize,col,order);
    }
}
