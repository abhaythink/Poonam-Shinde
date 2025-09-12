package thinkitive.Pagination.Repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import thinkitive.Pagination.Entity.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    Page<Book> findAll(Pageable pageable);

    Page<Book> findAllByPrizeLessThan(double prize, Pageable pageable);

    Page<Book> findAllByPublishyearGreaterThan(String publishyear, Pageable pageable);
}
