package org.example.validation.validator;

import org.example.token.provider.DummySlackTokenProvider;
import org.example.token.provider.TokenProvider;
import org.example.validation.actions.DummySlackArchiveChannelActionValidator;
import org.example.validation.actions.ValidatableAction;
import org.example.validation.actions.factory.ValidationActionFactory;
import org.example.validation.permission.GrantedPermission;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TokenValidatorTest {

    @Test
    void validateInvalidEmptyToken() {
        TokenProvider emptyToken = new DummySlackTokenProvider("");
        TokenValidator validator = new TokenValidator(ValidationActionFactory.allValidators());

        TokenValidatorResult validationResult = validator.validate(emptyToken.getToken());

        assertFalse(validationResult.getErrors().isEmpty());
        assertTrue(validationResult.getPermissions().isEmpty());
        assertEquals(TokenValidatorStatus.FAILED, validationResult.getStatus());
    }

    @Test
    void validateTokenWithSingleArchiveChannelPermission() {
        TokenProvider archiveChannelToken = DummySlackTokenProvider.withSinglePermission(new DummySlackArchiveChannelActionValidator());
        TokenValidator validator = new TokenValidator(ValidationActionFactory.allValidators());

        TokenValidatorResult validationResult = validator.validate(archiveChannelToken.getToken());

        assertFalse(validationResult.getErrors().isEmpty());
        assertEquals(1, validationResult.getPermissions().size());
        assertTrue(validationResult.getPermissions().contains(GrantedPermission.CHANNEL_ARCHIVE));
        assertEquals(TokenValidatorStatus.SUCCESS, validationResult.getStatus());
    }

    @Test
    void validateTokenWithChannelPermissions() {
        List<ValidatableAction> actionValidators = ValidationActionFactory.channelActionValidators();

        List<GrantedPermission> permissions = actionValidators.stream().map(ValidatableAction::getPermission).toList();

        TokenProvider archiveChannelToken = DummySlackTokenProvider.withPermissions(actionValidators);
        TokenValidator validator = new TokenValidator(actionValidators);

        TokenValidatorResult validationResult = validator.validate(archiveChannelToken.getToken());

        assertTrue(validationResult.getErrors().isEmpty());
        assertEquals(actionValidators.size(), validationResult.getPermissions().size());
        assertTrue(validationResult.getPermissions().containsAll(permissions));
        assertEquals(TokenValidatorStatus.SUCCESS, validationResult.getStatus());
    }

    @Test
    void validateTokenWithMessagePermissions() {
        List<ValidatableAction> actionValidators = ValidationActionFactory.messageActionValidators();

        List<GrantedPermission> permissions = actionValidators.stream().map(ValidatableAction::getPermission).toList();

        TokenProvider archiveChannelToken = DummySlackTokenProvider.withPermissions(actionValidators);
        TokenValidator validator = new TokenValidator(actionValidators);

        TokenValidatorResult validationResult = validator.validate(archiveChannelToken.getToken());

        assertTrue(validationResult.getErrors().isEmpty());
        assertEquals(actionValidators.size(), validationResult.getPermissions().size());
        assertTrue(validationResult.getPermissions().containsAll(permissions));
        assertEquals(TokenValidatorStatus.SUCCESS, validationResult.getStatus());
    }

    @Test
    void validateTokenWithAllPermissions() {
        TokenProvider archiveChannelToken = DummySlackTokenProvider.withAllPermissions();
        TokenValidator validator = new TokenValidator(ValidationActionFactory.allValidators());

        TokenValidatorResult validationResult = validator.validate(archiveChannelToken.getToken());

        assertTrue(validationResult.getErrors().isEmpty());
        assertEquals(GrantedPermission.values().length, validationResult.getPermissions().size());
        assertTrue(validationResult.getPermissions().containsAll(Arrays.stream(GrantedPermission.values()).toList()));
        assertEquals(TokenValidatorStatus.SUCCESS, validationResult.getStatus());
    }
}