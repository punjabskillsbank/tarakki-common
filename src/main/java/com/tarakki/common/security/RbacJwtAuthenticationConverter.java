package com.tarakki.common.security;

import com.tarakki.common.entity.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

/**
 * Converts a validated JWT into a {@link JwtAuthenticationToken} populated with platform-level
 * authorities only. Resource-scoped (organization / board) roles and permissions are evaluated
 * per target resource by each service's access evaluator.
 */
@RequiredArgsConstructor
public class RbacJwtAuthenticationConverter implements Converter<Jwt, AbstractAuthenticationToken> {

    private final Function<String, Optional<Role>> roleWithPermissionsLookup;

    @Override
    public AbstractAuthenticationToken convert(Jwt jwt) {
        Collection<GrantedAuthority> authorities = List.of();
        if (RoleCodes.PLATFORM_ADMIN.equalsIgnoreCase(jwt.getClaimAsString("role"))) {
            authorities = loadPlatformAdminAuthorities();
        }
        return new JwtAuthenticationToken(jwt, authorities, jwt.getSubject());
    }

    private Collection<GrantedAuthority> loadPlatformAdminAuthorities() {
        List<GrantedAuthority> authorities = new ArrayList<>();
        authorities.add(new SimpleGrantedAuthority("ROLE_" + RoleCodes.PLATFORM_ADMIN));

        roleWithPermissionsLookup.apply(RoleCodes.PLATFORM_ADMIN)
                .map(role -> role.getPermissions())
                .ifPresent(permissions -> permissions.stream()
                        .map(permission -> permission.getPermissionName())
                        .map(SimpleGrantedAuthority::new)
                        .forEach(authorities::add));

        return authorities;
    }
}
