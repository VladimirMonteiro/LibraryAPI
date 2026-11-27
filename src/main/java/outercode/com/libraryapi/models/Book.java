package outercode.com.libraryapi.models;

import jakarta.persistence.*;
import lombok.*;
import outercode.com.libraryapi.models.enums.GenreType;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
@Entity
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

    @Column(precision = 18, scale = 2)
    private Double price;

    @ManyToOne
    @JoinColumn(name = "author_id")
    private Author author;
}
