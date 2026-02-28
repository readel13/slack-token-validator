package org.example.validation.actions;

import org.apache.commons.lang3.StringUtils;
import org.example.validation.result.GrantedPermission;
import org.example.validation.result.ValidationActionResult;

public class DummySlackArchiveChannelActionValidator implements ValidatableAction {

    private static final String TOKEN_KEY = "channel_archive";

    @Override
    public String getTokenKey() {
        return TOKEN_KEY;
    }

    @Override
    public GrantedPermission getPermission() {
        return GrantedPermission.CHANNEL_ARCHIVE;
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
