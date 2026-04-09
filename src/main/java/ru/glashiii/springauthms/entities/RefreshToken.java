package ru.glashiii.springauthms.entities;


import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

import static aQute.bnd.annotation.headers.Resolution.optional;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RefreshToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true)
    private String token;

    @ManyToOne(optional = false)
    private UserInfo user;

    @Column(nullable = false)
    private Instant expiresAt;
}
