package org.example.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name="lokaal", uniqueConstraints = @UniqueConstraint(columnNames = {"name", "campus_name"}))
public class Lokaal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message="Naam is verplicht")
    private String name;

    @NotBlank(message="Type is verplicht")
    private String type;

    @Min(value=1, message="Aantal personen kan niet minder zijn dan 1")
    private int capacity;

    private String firstNameLastName;

    private int floor;


@ManyToOne
@JoinColumn(name = "campus_name", nullable = false)
@NotNull(message="Campus is verplicht")
private  Campus campus;

public Lokaal() {

}

public Lokaal(String name, String type, int capacity, String firstNameLastName, int floor, Campus campus){
    this.name = name;
    this.type = type;
    this.capacity = capacity;
    this.firstNameLastName = firstNameLastName;
    this.floor = floor;
    this.campus = campus;
}

public Long getId() {
    return id;
}

public String getName() {
    return name;
}

public void setName(String name) {
    this.name = name;
}

public String getType() {
    return type;
}

public void setType(String type) {
    this.type = type;
}

public int getCapacity() {
    return capacity;
}

public void setCapacity(int capacity) {
    this.capacity = capacity;
}

public String getFirstNameLastName(){
    return firstNameLastName;
}

public void setFirstNameLastName(String firstNameLastName){
    this.firstNameLastName = firstNameLastName;
}

public int getFloor(){
    return floor;
}
public void setFloor(int floor){
    this.floor = floor;
}
public Campus getCampus(){
    return campus;
}
public void setCampus(Campus campus){
    this.campus = campus;
}
}