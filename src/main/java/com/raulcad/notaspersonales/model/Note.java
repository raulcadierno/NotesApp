package com.raulcad.notaspersonales.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name="note")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString // Lombok: genera método toString() para debugging
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
// Solo compara entidades por ID (best practice en JPA)
// Evita problemas con lazy loading y es más eficiente
public class Note {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El titulo es obligatorio")
    @Size(max = 255, message = "Title cannot be bigger than 255 characters")
    @Column(nullable = false)
    private String title;

    @NotBlank(message = "El content es obligatorio")
    @Size(max = 255, message = "Content cannot be bigger than 1000 characters")
    @Column(nullable = false)
    private String content;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false, nullable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "last_modified", nullable = false)
    private LocalDateTime lastModified;
}
