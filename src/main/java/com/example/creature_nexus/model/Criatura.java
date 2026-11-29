package com.example.creature_nexus.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "criatura")
public class Criatura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre de la criatura no debe estar vacio.")
    @Size(max = 100, message = "El nombre no puede superar los 100 caracteres.")
    @Column(unique = true, length = 100, nullable = false)
    private String nombre;

    @Min(value = 1, message = "El ataque debe ser como mínimo 1")
    @Max(value = 10, message = "El ataque no puede ser superior a 10")
    @Column(nullable = false)
    private int ataque;

    @Min(value = 1, message = "La defensa debe ser como mínimo 1")
    @Max(value = 10, message = "La defensa no puede ser superior a 10")
    @Column(nullable = false)
    private int defensa;

    @Column(nullable = false)
    private int coste;

    @Column(length = 255)
    private String imagen;

    @NotNull(message = "Debes selccionar un elemento para la criatura.")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "elemento_id", nullable = false)
    private Elemento elemento;

    @ManyToMany(mappedBy = "criaturas")
    private List<Mazo> mazos = new ArrayList<>();


    public Criatura(Long id, String nombre, int ataque, int defensa, int coste, String imagen, Elemento elemento, List<Mazo> mazos) {
        this.id = id;
        this.nombre = nombre;
        this.ataque = ataque;
        this.defensa = defensa;
        this.coste = coste;
        this.imagen = imagen;
        this.elemento = elemento;
        this.mazos = mazos;
    }

    public Criatura() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getAtaque() {
        return ataque;
    }

    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }

    public int getDefensa() {
        return defensa;
    }

    public void setDefensa(int defensa) {
        this.defensa = defensa;
    }

    public int getCoste() {
        return coste;
    }

    public void setCoste(int coste) {
        this.coste = coste;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public Elemento getElemento() {
        return elemento;
    }

    public void setElemento(Elemento elemento) {
        this.elemento = elemento;
    }

    public List<Mazo> getMazos() {
        return mazos;
    }

    public void setMazos(List<Mazo> mazos) {
        this.mazos = mazos;
    }
}
