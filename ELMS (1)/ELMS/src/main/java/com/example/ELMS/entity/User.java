package com.example.ELMS.entity;

import com.example.ELMS.enums.Role;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "users")

public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    private String userName;

    @Column(unique = true, nullable = false)
    private String email;

    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;

    private LocalDateTime createdAt = LocalDateTime.now();

    // Manager → Employee mapping
    @ManyToOne
    @JoinColumn(name = "manager_id")
    private User manager;


    @OneToMany(mappedBy = "manager")
    private List<User> teamMembers;


}



