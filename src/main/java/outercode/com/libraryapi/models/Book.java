package outercode.com.libraryapi.models;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import outercode.com.libraryapi.models.enums.GenreType;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
@Entity
@EntityListeners(AuditingEntityListener.class)
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 20)
    private String isbn;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(nullable = false)
    private LocalDate publishDate;

    @Column(nullable = false, length = 30)
    @Enumerated(EnumType.STRING)
    private GenreType genre;

    private Double price;

    @ManyToOne
    @JoinColumn(name = "author_id")
    private Author author;

    @CreatedDate
    private LocalDateTime registerDate;

    @LastModifiedDate
    private LocalDateTime updateDate;

    private UUID userId;
}
