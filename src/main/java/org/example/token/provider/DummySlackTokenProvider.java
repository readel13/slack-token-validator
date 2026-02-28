package org.example.token.provider;

import org.example.validation.actions.ValidatableAction;
import org.example.validation.actions.factory.ValidationActionFactory;

import java.util.List;
import java.util.stream.Collectors;

public class DummySlackTokenProvider implements TokenProvider {

    private final String token;

    public DummySlackTokenProvider(String token) {
        this.token = token;
    }

    @Override
    public String getToken() {
        return token;
    }

    // For testing purposes
    public static DummySlackTokenProvider withAllPermissions() {
        String token = formatToken(ValidationActionFactory.allValidators());
        return new DummySlackTokenProvider(token);
    }

    public static DummySlackTokenProvider withSinglePermission(ValidatableAction action) {
        return new DummySlackTokenProvider(action.getTokenKey());
    }

    public static DummySlackTokenProvider withPermissions(List<ValidatableAction> actions) {
        return new DummySlackTokenProvider(formatToken(actions));
    }

    private static String formatToken(List<ValidatableAction> actions) {
        return actions.stream().map(ValidatableAction::getTokenKey).collect(Collectors.joining("|"));
    }
}
