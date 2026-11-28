package outercode.com.libraryapi.controllers;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import outercode.com.libraryapi.dto.author.AuthorResponseDTO;
import outercode.com.libraryapi.dto.author.CreateAuthorRequestDTO;
import outercode.com.libraryapi.services.AuthorService;

@RestController
@AllArgsConstructor
@RequestMapping("/authors")
public class AuthorController {

    private AuthorService service;

    @PostMapping
    public ResponseEntity<AuthorResponseDTO> saveAuthor(@RequestBody CreateAuthorRequestDTO dto) {

        var newAuthor = service.save(dto);

        ServletUriComponentsBuilder.fromCurrentRequest()
                .path("{id}")
                .buildAndExpand(newAuthor.id())
                .toUri();
        return ResponseEntity.status(HttpStatus.CREATED).body(newAuthor);
    }
}
