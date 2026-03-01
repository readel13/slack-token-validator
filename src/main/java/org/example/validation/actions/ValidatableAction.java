package org.example.validation.actions;

import org.example.validation.permission.GrantedPermission;

public interface ValidatableAction {

    // for testing purposes
    String getTokenKey();

    GrantedPermission getPermission();

    ValidationActionResult validate(String token);
}
