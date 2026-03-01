package org.example.validation.validator;

import lombok.Builder;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;
import org.example.validation.permission.GrantedPermission;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder(toBuilder = true)
public class TokenValidatorResult {

    private TokenValidatorStatus status;

    @Builder.Default
    private List<String> errors = new ArrayList<>();

    @Builder.Default
    private List<GrantedPermission> permissions = new ArrayList<>();

    public void addPermission(GrantedPermission permission) {
        permissions.add(permission);
    }

    public void addError(String error) {
        if (StringUtils.isBlank(error)) {
            return;
        }

        errors.add(error);
    }

    public boolean hasErrors() {
        return !errors.isEmpty();
    }
}
