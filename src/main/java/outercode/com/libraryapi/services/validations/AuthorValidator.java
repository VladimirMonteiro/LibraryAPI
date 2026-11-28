package outercode.com.libraryapi.services.validations;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import outercode.com.libraryapi.exceptions.DuplicateRegisterException;
import outercode.com.libraryapi.models.Author;
import outercode.com.libraryapi.repositories.AuthorRepository;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class AuthorValidator {

    private final AuthorRepository repository;

    public void validate(Author author) {
        if (authorAlreadyExists(author)) {
            throw new DuplicateRegisterException("Author already Exists");
        }

    }

    private boolean authorAlreadyExists(Author author) {
        Optional<Author> authorExists = repository
                .findByNameAndDateBirthAndNationality(author.getName(), author.getDateBirth(), author.getNationality());

        if (author.getId() == null) {
            return  authorExists.isPresent();
        }

        return !author.getId().equals(authorExists.get().getId()) && authorExists.isPresent();
    }
}
