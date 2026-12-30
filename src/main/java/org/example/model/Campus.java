package org.example.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Campus {
    @Id
    @NotBlank(message="Naam is verplicht")
    private String name;

    @NotBlank(message="Adres is verplicht")
    private String address;

    // gebruik int want dat kan sowieso niet null zijn
    @Min(value=0, message="Aantal parkeerplaatsen kan niet minder zijn dan 0")
    private int parkingSpaces;

    @OneToMany(mappedBy = "campus", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Lokaal> lokalen = new ArrayList<>();

    public Campus() {
    }

    public Campus(String name, String address, int parkingSpaces) {
        this.name = name;
        this.address = address;
        this.parkingSpaces = parkingSpaces;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getParkingSpaces() {
        return parkingSpaces;
    }

    public void setParkingSpaces(int parkingSpaces) {
        this.parkingSpaces = parkingSpaces;
    }

    public List<Lokaal> getLokalen(){
        return lokalen;
    }

    public void setLokalen(List<Lokaal> lokalen){
        this.lokalen = lokalen;
    }
    public int getAantalLokalen(){
        return lokalen.size();
    }
}
