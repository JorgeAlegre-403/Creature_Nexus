package com.example.creature_nexus.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "mazo")
public class Mazo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 20, unique = true)
    private String codigo;

    @NotBlank(message = "El nombre del mazo no puede estar vacío")
    @Size(max = 100, message = "El nombre del mazo no puede superar los 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(name = "es_predeterminado", nullable = false)
    private boolean esPredeterminado = false;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "mazo_criatura",
            joinColumns = @JoinColumn(name = "mazo_id"),
            inverseJoinColumns = @JoinColumn(name = "criatura_id")
    )
    private List<Criatura> criaturas = new ArrayList<>();


    public Mazo(Long id, String nombre, boolean esPredeterminado, List<Criatura> criaturas) {
        this.id = id;
        this.nombre = nombre;
        this.esPredeterminado = esPredeterminado;
    }

    public Mazo() {
    }

    public int getCosteTotal() {
        return criaturas.stream()
                .mapToInt(Criatura::getCoste)
                .sum();
    }

    public long getCantidadPorElemento(String nombreElemento) {
        return criaturas.stream()
                .filter(c -> c.getElemento() != null && nombreElemento.equalsIgnoreCase(c.getElemento().getNombre()))
                .count();
    }

    public boolean esValido() {
        if (criaturas.size() != 8) return false;
        if (getCosteTotal() > 100) return false;
        if (getCantidadPorElemento("Fuego") < 2) return false;
        if (getCantidadPorElemento("Agua") < 2) return false;
        if (getCantidadPorElemento("Planta") < 2) return false;
        return true;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean isEsPredeterminado() {
        return esPredeterminado;
    }

    public void setEsPredeterminado(boolean esPredeterminado) {
        this.esPredeterminado = esPredeterminado;
    }

    public List<Criatura> getCriaturas() {
        return criaturas;
    }

    public void setCriaturas(List<Criatura> criaturas) {
        this.criaturas = criaturas;
    }
}