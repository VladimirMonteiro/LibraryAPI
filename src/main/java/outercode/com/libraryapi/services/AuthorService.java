package outercode.com.libraryapi.services;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import outercode.com.libraryapi.dto.author.AuthorResponseDTO;
import outercode.com.libraryapi.dto.author.CreateAuthorRequestDTO;
import outercode.com.libraryapi.dto.author.UpdateAuthorRequestDTO;
import outercode.com.libraryapi.models.Author;
import outercode.com.libraryapi.repositories.AuthorRepository;
import outercode.com.libraryapi.services.validations.AuthorValidator;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthorService {

    private final AuthorRepository repository;
    private final AuthorValidator validator;

    public AuthorResponseDTO save(CreateAuthorRequestDTO dto) {
        var newAuthor = new Author();
        newAuthor.setName(dto.name());
        newAuthor.setDateBirth(dto.dateBirth());
        newAuthor.setNationality(dto.nationality());

        validator.validate(newAuthor);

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

    public List<AuthorResponseDTO> search(String name, String nationality) {
        if (name != null && nationality != null) {
            return repository.findByNameAndNationality(name, nationality)
                    .stream()
                    .map(a -> new AuthorResponseDTO(
                            a.getId(),
                            a.getName(),
                            a.getDateBirth(),
                            a.getNationality()
                    )).toList();
        }
        if (name != null) {
            return repository.findByName(name)
                    .stream()
                    .map(a -> new AuthorResponseDTO(
                            a.getId(),
                            a.getName(),
                            a.getDateBirth(),
                            a.getNationality()
                    )).toList();
        }

        if (nationality != null) {
            return repository.findByNationality(nationality)
                    .stream()
                    .map(a -> new AuthorResponseDTO(
                            a.getId(),
                            a.getName(),
                            a.getDateBirth(),
                            a.getNationality()
                    )).toList();
        }
        return repository.findAll()
                .stream()
                .map(a -> new AuthorResponseDTO(
                        a.getId(),
                        a.getName(),
                        a.getDateBirth(),
                        a.getNationality()
                )).toList();
    }

    public AuthorResponseDTO update(UUID id, UpdateAuthorRequestDTO dto) {
        if (id == null) {
            throw new IllegalArgumentException("");
        }

        var author = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not exits"));

        author.setName(dto.name());
        author.setDateBirth(dto.dateBirth());
        author.setNationality(dto.nationality());

        repository.save(author);

        return new AuthorResponseDTO(
                author.getId(),
                author.getName(),
                author.getDateBirth(),
                author.getNationality()
        );
    }
}
