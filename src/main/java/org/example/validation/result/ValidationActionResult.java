package org.example.validation.result;

import lombok.Builder;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

@Data
@Builder(toBuilder = true)
public class ValidationActionResult {

    private String error;

    private GrantedPermission grantedPermission;

    public boolean hasErrors() {
        return StringUtils.isNoneBlank(error);
    }
}
