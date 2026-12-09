package outercode.com.libraryapi.dto.author;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record CreateAuthorRequestDTO(
        @NotBlank(message = "O nome é obrigatório.")
        @Size(min = 2, max = 100, message = "campo maior que o padrão.")
        String name,
        @NotNull(message = "A data de nascimento é obrigatória.")
        @Past(message = "Data de nascimento inválida.")
        LocalDate dateBirth,
        @NotBlank(message = "A nacionalidade é obrigatória.")
        @Size(min = 1, max = 50, message = "campo maior que o padrão.")
        String nationality) {
}
