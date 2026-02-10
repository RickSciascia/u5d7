package ricksciascia.u5d7.controllers;

import org.springframework.web.bind.annotation.*;
import ricksciascia.u5d7.entities.Author;
import ricksciascia.u5d7.payloads.AuthorPayload;


import java.util.List;

@RestController
@RequestMapping("/authors")
public class AuthorsController {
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
    }
//    GET /authors/123 => ritorna un singolo autore

    @GetMapping("/{authorId}")
    public Author getAutore(@PathVariable long authorId) {

    }
//    POST
//    POST /authors => crea un nuovo autore
    @PostMapping
    public Author saveAutore(@RequestBody AuthorPayload payload) {

    }
//    PUT
//    PUT /authors/123 => modifica lo specifico autore
    @PutMapping("/{authorId}")
    public Author editAutore(@RequestBody AuthorPayload payload, @PathVariable long authorId) {


    }
//    DELETE
//    DELETE /authors/123 => cancella lo specifico autore
    @DeleteMapping("/{authorId}")
    public void deleteAutore() {

    }

}
