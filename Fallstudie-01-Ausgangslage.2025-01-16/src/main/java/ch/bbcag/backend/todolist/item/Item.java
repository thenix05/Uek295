package ch.bbcag.backend.todolist.item;

import ch.bbcag.backend.todolist.person.Person;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @description
    private String description;

    private String name;

    @Column(insertable = false)
    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "person_id")
    private Person person;

    private boolean done;

}
