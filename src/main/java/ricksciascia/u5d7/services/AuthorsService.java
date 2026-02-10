package ricksciascia.u5d7.services;

import org.springframework.stereotype.Service;
import ricksciascia.u5d7.entities.Author;
import ricksciascia.u5d7.exceptions.NotFoundException;
import ricksciascia.u5d7.payloads.AuthorPayload;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class AuthorsService {
    private List<Author> authorsDB = new ArrayList<>();

//  POST
    public Author saveAuthor(AuthorPayload payload) {
//        prendo AuthorPayload (struttura diversa) e lo converto in oggetto author estrapolando i dati e istanziando un nuovo oggetto Author
        Author autoreDaSalvare = new Author(payload.getName(), payload.getSurname(),
                payload.getEmail(), payload.getDataDiNascita());
//        qui in un contesto reale dovrei invocare il metodo della repository per salvare l autore!
        this.authorsDB.add(autoreDaSalvare);
        System.out.println("L'utente " + autoreDaSalvare.getId() + " è stato aggiunto correttamente!");
//        ritorno l'oggetto istanziato (!= da quello fornito in quanto ci saranno i generatedValue
        return autoreDaSalvare;
    }

//  GET
    public List<Author> findAllAuthors() {
        return this.authorsDB;
    }
//  GET specifica
    public Author getAuthorById(long authorId) {
//      inizializzo l autore trovato a null
        Author autoreTrovato = null;
//        per ogni autore (in questo caso dell array, poi sarà dal db)
        for(Author author : this.authorsDB) {
//            se uno di questi che sto ciclando è uguale al idAutore passato via param
            if(author.getId() == authorId) autoreTrovato = author;
        }
        if(autoreTrovato == null) throw new NotFoundException(authorId);
        return autoreTrovato;
    }

//  PUT

    public Author updateAuthorById(long authorId, AuthorPayload payload) {
        Author trovato = null;
        for(Author author : this.authorsDB) {
            if(author.getId() == authorId) {
                trovato = author;
                trovato.setName(payload.getName());
                trovato.setSurname(payload.getSurname());
                trovato.setEmail(payload.getEmail());
                trovato.setDataDiNascita(payload.getDataDiNascita());
            }
        }
        if(trovato == null) throw new NotFoundException(authorId);
        return trovato;
    }

//  DELETE
    public void deleteAuthorById(long authorId) {
        Author found = null;
        for(Author author: this.authorsDB) {
            if(author.getId() == authorId) found = author;
        }
        if(found == null) throw new NotFoundException(authorId);
        this.authorsDB.remove(found);
    }
}
