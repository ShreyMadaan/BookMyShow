package org.example.bookmyshow.model;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Movie extends BaseModel{
    private String Title;
    private String director;
    private String description;
    private String year;
    private String genre;
    private String rating;
    @ManyToMany
    private List<Artist> cast;
    @Enumerated
    @ElementCollection
    private List<Features> features;
    @Enumerated
    @ElementCollection
    private List<Language> languages;
}
