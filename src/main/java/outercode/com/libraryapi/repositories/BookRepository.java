package outercode.com.libraryapi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import outercode.com.libraryapi.models.Book;

import java.util.UUID;

public interface BookRepository extends JpaRepository<UUID, Book> {
}
