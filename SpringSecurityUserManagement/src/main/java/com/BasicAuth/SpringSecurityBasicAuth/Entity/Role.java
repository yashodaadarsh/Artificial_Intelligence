package com.BasicAuth.SpringSecurityBasicAuth.Entity;

import java.util.Set;

public enum Role {
    ADMIN(Set.of(Permissions.WHETHER_READ,Permissions.WHETHER_WRITE,Permissions.WHETHER_DELETE)),
    USER(Set.of(Permissions.WHETHER_READ));
    private final Set<Permissions> permissions;

    Role(Set<Permissions> permissions) {
        this.permissions = permissions;
    }

    public Set<Permissions> getPermissions() {
        return permissions;
    }
}
