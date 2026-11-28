package outercode.com.libraryapi.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import outercode.com.libraryapi.dto.author.AuthorResponseDTO;
import outercode.com.libraryapi.dto.author.CreateAuthorRequestDTO;
import outercode.com.libraryapi.models.Author;
import outercode.com.libraryapi.repositories.AuthorRepository;

import java.util.UUID;

@Service
@AllArgsConstructor
public class AuthorService {

    private AuthorRepository repository;

    public AuthorResponseDTO save(CreateAuthorRequestDTO dto) {
        var newAuthor = new Author();
        newAuthor.setName(dto.name());
        newAuthor.setDateBirth(dto.dateBirth());
        newAuthor.setNationality(dto.nationality());

        repository.save(newAuthor);

        return new AuthorResponseDTO(
                newAuthor.getId(),
                newAuthor.getName(),
                newAuthor.getDateBirth(),
                newAuthor.getNationality());
    }

    public AuthorResponseDTO findById(UUID id) {
        var author = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not exists."));

        return new AuthorResponseDTO(
                author.getId(),
                author.getName(),
                author.getDateBirth(),
                author.getNationality()
        );
    }

    public void delete(UUID id) {
        var author = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not exists."));
        repository.deleteById(author.getId());
    }
}
