package org.example.validation.validator;

import org.example.validation.actions.ValidatableAction;

import java.util.List;

public class TokenValidator {

    private static final String ERROR_FORMAT = "%s: '%s'";

    private final List<ValidatableAction> validatableActions;

    public TokenValidator(List<ValidatableAction> validatableActions) {
        this.validatableActions = validatableActions;
    }

    public TokenValidatorResult validate(String token) {
        var result = TokenValidatorResult.builder().build();

        int successCount = 0;

        for (var action : validatableActions) {
            var validationResult = action.validate(token);

            if (validationResult.hasErrors()) {
                result.addErrors(ERROR_FORMAT.formatted(action.getPermission().name(), validationResult.getError()));
            } else {
                result.addPermission(validationResult.getGrantedPermission());
                successCount++;
            }
        }

        result.setStatus(successCount > 0 ? TokenValidatorStatus.SUCCESS : TokenValidatorStatus.FAILED);

        return result;
    }
}
