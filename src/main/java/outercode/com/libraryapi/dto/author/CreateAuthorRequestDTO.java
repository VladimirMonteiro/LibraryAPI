package outercode.com.libraryapi.dto.author;

import java.time.LocalDate;

public record CreateAuthorRequestDTO(String name, LocalDate dateBirth, String nationality) {
}
