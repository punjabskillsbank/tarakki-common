package com.tarakki.common.security;

import com.tarakki.common.entity.Permission;
import com.tarakki.common.entity.Role;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.oauth2.jwt.Jwt;

import java.time.Instant;
import java.util.Arrays;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RbacJwtAuthenticationConverterTest {

    @Mock
    private Function<String, Optional<Role>> roleWithPermissionsLookup;

    private RbacJwtAuthenticationConverter converter;
    private UUID memberId;

    @BeforeEach
    void setUp() {
        converter = new RbacJwtAuthenticationConverter(roleWithPermissionsLookup);
        memberId = UUID.randomUUID();
    }

    @Test
    void convert_shouldAssignPlatformAdminRoleAndPermissionsWhenRoleClaimIsPlatformAdmin() {
        Role platformAdminRole = roleWithPermissions(
                RoleCodes.PLATFORM_ADMIN,
                PermissionCodes.CAN_LIST_BOARD,
                PermissionCodes.CAN_DELETE_BOARD
        );

        when(roleWithPermissionsLookup.apply(RoleCodes.PLATFORM_ADMIN))
                .thenReturn(Optional.of(platformAdminRole));

        AbstractAuthenticationToken token = converter.convert(jwt(memberId.toString(), RoleCodes.PLATFORM_ADMIN));
        Set<String> authorities = authorityNames(token);

        assertEquals(memberId.toString(), token.getName());
        assertTrue(authorities.contains("ROLE_" + RoleCodes.PLATFORM_ADMIN));
        assertTrue(authorities.contains(PermissionCodes.CAN_LIST_BOARD));
        assertTrue(authorities.contains(PermissionCodes.CAN_DELETE_BOARD));
    }

    @Test
    void convert_shouldNotFlattenResourceRolesIntoJwtAuthoritiesWhenNotPlatformAdmin() {
        AbstractAuthenticationToken tokenWithoutClaim = converter.convert(jwt(memberId.toString(), null));
        assertEquals(memberId.toString(), tokenWithoutClaim.getName());
        assertTrue(tokenWithoutClaim.getAuthorities().isEmpty());

        AbstractAuthenticationToken tokenWithBoardClaim = converter.convert(jwt(memberId.toString(), RoleCodes.BOARD_ADMIN));
        assertTrue(tokenWithBoardClaim.getAuthorities().isEmpty());

        verifyNoInteractions(roleWithPermissionsLookup);
    }

    private Role roleWithPermissions(String roleName, String... permissionNames) {
        Set<Permission> permissions = Arrays.stream(permissionNames)
                .map(name -> Permission.builder().permissionName(name).build())
                .collect(Collectors.toSet());
        return Role.builder()
                .roleId(1L)
                .roleName(roleName)
                .roleDescription(roleName)
                .permissions(permissions)
                .build();
    }

    private Set<String> authorityNames(AbstractAuthenticationToken token) {
        return token.getAuthorities().stream()
                .map(authority -> authority.getAuthority())
                .collect(Collectors.toSet());
    }

    private Jwt jwt(String subject, String roleClaim) {
        Jwt.Builder builder = Jwt.withTokenValue("token")
                .header("alg", "HS256")
                .subject(subject)
                .issuedAt(Instant.now())
                .expiresAt(Instant.now().plusSeconds(3600));
        if (roleClaim != null) {
            builder.claim("role", roleClaim);
        }
        return builder.build();
    }
}
