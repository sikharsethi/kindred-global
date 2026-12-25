package com.kindred_backend.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 80)
    private String name;

    @Column(nullable = false, unique = true, length = 120)
    private String email;

    @Column(nullable = false)
    private Integer age;

    @Column(nullable = false, length = 100)
    private String city;

    @Column(nullable = false, length = 80)
    private String country;

    @Column(nullable = false, length = 50)
    private String region;

    @Column(nullable = false, length = 60)
    private String timezone;

    @Column(name = "connection_goal", nullable = false, length = 60)
    private String connectionGoal;

    @Column(length = 500)
    private String bio;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "user_interests", joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "interest", length = 60)
    @Builder.Default
    private Set<String> interests = new HashSet<>();

    @Column(name = "native_language", length = 40)
    private String nativeLanguage;

    @Column(name = "learning_language", length = 40)
    private String learningLanguage;

    @Column(name = "created_at", nullable = false, updatable = false)
    @Builder.Default
    private Instant createdAt = Instant.now();
}