package org.example.validation.actions;

import org.apache.commons.lang3.StringUtils;
import org.example.validation.result.GrantedPermission;
import org.example.validation.result.ValidationActionResult;

public class DummySlackSendMessageActionValidator implements ValidatableAction {

    private static final String TOKEN_KEY = "message_send";

    @Override
    public String getTokenKey() {
        return TOKEN_KEY;
    }

    @Override
    public GrantedPermission getPermission() {
        return GrantedPermission.MESSAGE_SEND;
    }

    @Override
    public ValidationActionResult validate(String token) {
        if (StringUtils.isBlank(token)) {
            return ValidationActionResult.builder()
                    .error("Token must be present")
                    .grantedPermission(null)
                    .build();
        }

        return token.contains(TOKEN_KEY)
                ? ValidationActionResult.builder().grantedPermission(getPermission()).build()
                : ValidationActionResult.builder().error("Access denied").grantedPermission(null).build();
    }
}
