package org.example.validation.actions;

import lombok.Builder;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;
import org.example.validation.permission.GrantedPermission;

@Data
@Builder(toBuilder = true)
public class ValidationActionResult {

    private String error;

    private GrantedPermission grantedPermission;

    public boolean hasErrors() {
        return StringUtils.isNoneBlank(error);
    }
}
