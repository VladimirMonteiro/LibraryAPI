package outercode.com.libraryapi.dto.author;

import java.time.LocalDate;

public record UpdateAuthorRequestDTO(String name, LocalDate dateBirth, String nationality) {
}
