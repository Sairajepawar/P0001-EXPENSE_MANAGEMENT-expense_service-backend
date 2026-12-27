package com.sairaj.expense.tracker.dto;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

/**
 * Principal populated from a validated JWT.
 * The expense service does not own user credentials, so only the user id
 * (JWT subject) is needed to authorize access to expenses.
 */
public class AuthenticatedUser implements UserDetails {

    private final UUID id;

    public AuthenticatedUser(UUID id) {
        this.id = id;
    }

    public UUID getId() {
        return id;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public String getPassword() {
        return null;
    }

    @Override
    public String getUsername() {
        return id.toString();
    }
}
