package org.example.security;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "users") // elkerülve az SQL-ben foglalt "user" kulcsszót
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role; // csak "USER" vagy "ADMIN", nem kell "ROLE_"!

    // UserDetails interfész metódusai:

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Itt hozzáadjuk a szükséges ROLE_ prefixet
        return List.of(new SimpleGrantedAuthority("ROLE_" + role));
    }

    @Override
    public boolean isAccountNonExpired() {
        return true; // nem jár le az account
    }

    @Override
    public boolean isAccountNonLocked() {
        return true; // nincs letiltva
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true; // a jelszó nem járt le
    }

    @Override
    public boolean isEnabled() {
        return true; // az account aktív
    }
}
