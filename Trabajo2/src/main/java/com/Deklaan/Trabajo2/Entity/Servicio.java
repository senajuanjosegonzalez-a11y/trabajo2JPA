package com.Deklaan.Trabajo2.Entity;

//este json ignore es para evitar la recursividad infinita al serializar las reservas  
import com.fasterxml.jackson.annotation.JsonIgnore;
//este jakarta persistence es para las anotaciones de JPA
import jakarta.persistence.*;
//este lombok es para generar los getters, setters, constructores y el builder de la clase
import lombok.*;
//este java util es para usar la clase List en la relacion con las reservas
import java.util.List;

//este entity es para mapear la clase Servicio a una tabla en la base de datos
@Entity
//este table es para especificar el nombre de la tabla en la base de datos
@Table(name = "servicios")
//este data es para generar el toString, equals y hashCode de la clase
@Getter
//este setter es para generar los setters de la clase
@Setter
//este noargsconstructor es para generar el constructor sin argumentos de la clase
@NoArgsConstructor  
//este allargsconstructor es para generar el constructor con todos los argumentos de la clase
@AllArgsConstructor
//este builder es para generar el patron builder de la clase
@Builder

public class Servicio {
    //este id es para generar la clave primaria de la tabla servicios en la base de datos
    @Id
    //este generatedvalue es para generar el valor del id automaticamente al insertar un nuevo 
    //servicio en la base de datos
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //este column es para especificar que el nombre del servicio no puede ser nulo en la 
    // base de datos
    @Column(nullable = false)
    private String nombre;

    //este column es para especificar que la descripcion del servicio no puede ser nula en la 
    // base de datos
    @Column(nullable = false)
    private String descripcion;

    //este column es para especificar que el precio del servicio no puede ser nulo en la 
    // base de datos
    @Column(nullable = false)
    private Double precio;

    //este oneToMany es para establecer la relacion de uno a muchos entre el servicio y 
    //las reservas,
    @JsonIgnore
    @OneToMany(mappedBy = "servicio", cascade = CascadeType.ALL)
    private List<Reserva> reservas;
    
}
