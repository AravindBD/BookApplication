package com.example.BookApplication.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity                   // for class
@Data                    // for getter and setter
@NoArgsConstructor      // use for constructor
@AllArgsConstructor    // use for constructor without using parameters
public class Book {

    @Id
    @GeneratedValue  // id will auto generated with this

    private Integer id;
    private String title;
    private String author;
    private String genre;
    private String pages;
}
