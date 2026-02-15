package org.postservice.stud.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "animals")
@Getter
@Setter
@NoArgsConstructor
public class Animal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "owner") // колонка в Animals
    private User owner;

    @Column(name = "name")
    private String name;

    public Animal(String name) {
        this.name = name;
    }
    public void addOwner(User user) {
        this.owner = user;
        user.addAnimal(this);
    }


}
