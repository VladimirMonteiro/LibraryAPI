package outercode.com.libraryapi.controllers;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import outercode.com.libraryapi.dto.author.AuthorResponseDTO;
import outercode.com.libraryapi.dto.author.CreateAuthorRequestDTO;
import outercode.com.libraryapi.dto.author.UpdateAuthorRequestDTO;
import outercode.com.libraryapi.dto.messages.ErrorResponse;
import outercode.com.libraryapi.exceptions.DuplicateRegisterException;
import outercode.com.libraryapi.services.AuthorService;

import java.util.List;
import java.util.UUID;

@RestController
@AllArgsConstructor
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService service;

    @PostMapping
    public ResponseEntity<Object> saveAuthor(@RequestBody @Valid CreateAuthorRequestDTO dto) {
        try {
        var newAuthor = service.save(dto);

        ServletUriComponentsBuilder.fromCurrentRequest()
                .path("{id}")
                .buildAndExpand(newAuthor.id())
                .toUri();
        return ResponseEntity.status(HttpStatus.CREATED).body(newAuthor);
        } catch (DuplicateRegisterException e) {
            var errorDTO = ErrorResponse.conflictResponse(e.getMessage());
            return ResponseEntity.status(errorDTO.status()).body(errorDTO);

        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuthorResponseDTO> findById(@PathVariable UUID id) {
        try {
            var author = service.findById(id);
            return ResponseEntity.status(HttpStatus.OK).body(author);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        try {
            service.delete(id);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<AuthorResponseDTO>> search(@RequestParam(value = "name", required = false) String name,
                                                          @RequestParam(value = "nationality",
                                                                  required = false) String nationality) {
        return ResponseEntity.status(HttpStatus.OK).body(service.search(name, nationality));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AuthorResponseDTO> update(@PathVariable UUID id, @RequestBody UpdateAuthorRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.OK).body(service.update(id, dto));
    }
}
