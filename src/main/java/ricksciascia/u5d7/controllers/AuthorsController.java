package ricksciascia.u5d7.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ricksciascia.u5d7.entities.Author;
import ricksciascia.u5d7.payloads.AuthorPayload;
import ricksciascia.u5d7.services.AuthorsService;


import java.util.List;

@RestController
@RequestMapping("/authors")
public class AuthorsController {

    private final AuthorsService authorsService;

    @Autowired
    public AuthorsController(AuthorsService authorsService) {
        this.authorsService = authorsService;
    }

//    TODO:
//    GET /authors => ritorna la lista di autori
//    GET /authors/123 => ritorna un singolo autore
//    POST /authors => crea un nuovo autore
//    PUT /authors/123 => modifica lo specifico autore
//    DELETE /authors/123 => cancella lo specifico autore

//    GET Autori
//    GET /authors => ritorna la lista di autori
    @GetMapping
    public List<Author> getListaAutori() {
        return this.authorsService.findAllAuthors();
    }
//    GET /authors/123 => ritorna un singolo autore

    @GetMapping("/{authorId}")
    public Author getAutore(@PathVariable long authorId) {
        return this.authorsService.getAuthorById(authorId);

    }
//    POST
//    POST /authors => crea un nuovo autore
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Author saveAutore(@RequestBody AuthorPayload payload) {
        return this.authorsService.saveAuthor(payload);
    }
//    PUT
//    PUT /authors/123 => modifica lo specifico autore
    @PutMapping("/{authorId}")
    public Author editAutore(@RequestBody AuthorPayload payload, @PathVariable long authorId) {
        return this.authorsService.updateAuthorById(authorId,payload);

    }
//    DELETE
//    DELETE /authors/123 => cancella lo specifico autore
    @DeleteMapping("/{authorId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAutore(@PathVariable long authorId) {
        this.authorsService.deleteAuthorById(authorId);
    }

}
