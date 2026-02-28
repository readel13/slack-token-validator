package org.example.validation.actions;

import org.example.validation.result.GrantedPermission;
import org.example.validation.result.ValidationActionResult;

public interface ValidatableAction {

    // for testing purposes
    String getTokenKey();

    GrantedPermission getPermission();

    ValidationActionResult validate(String token);
}
