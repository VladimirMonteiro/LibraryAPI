package outercode.com.libraryapi.dto.author;

import java.time.LocalDate;
import java.util.UUID;

public record AuthorResponseDTO(UUID id, String name, LocalDate dateBirth, String nationality) {
}
