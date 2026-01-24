package guru.springframework.spring_6_webapp.services;

import org.springframework.stereotype.Service;

import guru.springframework.spring_6_webapp.domain.Author;
import guru.springframework.spring_6_webapp.repositories.AuthorRepository;

@Service
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;
    
    public AuthorServiceImpl(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Override
    public Iterable<Author> findAll() {
        // Implementation logic to retrieve all authors
        return authorRepository.findAll(); 
    }
    
}
