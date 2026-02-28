package org.example;

import org.example.token.provider.DummySlackTokenProvider;
import org.example.token.provider.TokenProvider;
import org.example.validation.actions.ValidatableAction;
import org.example.validation.actions.factory.ValidationActionFactory;
import org.example.validation.validator.TokenValidator;
import org.example.validation.validator.TokenValidatorResult;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<ValidatableAction> channelActions = ValidationActionFactory.channelActionValidators();
        TokenProvider tokenProvider = DummySlackTokenProvider.withPermissions(channelActions);
        TokenValidator tokenValidator = new TokenValidator(channelActions);

        TokenValidatorResult validationResult = tokenValidator.validate(tokenProvider.getToken());

        System.out.println(validationResult);
    }
}