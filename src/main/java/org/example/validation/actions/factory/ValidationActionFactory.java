package org.example.validation.actions.factory;

import org.example.validation.actions.*;

import java.util.List;

public class ValidationActionFactory {

    public static List<ValidatableAction> messageActionValidators() {
       return List.of(
                new DummySlackGetMessageActionValidator(),
                new DummySlackSendMessageActionValidator()
        );
    }

    public static List<ValidatableAction> channelActionValidators() {
        return List.of(
                new DummySlackCreateChannelActionValidator(),
                new DummySlackInviteToChannelActionValidator(),
                new DummySlackArchiveChannelActionValidator()
        );
    }

    public static List<ValidatableAction> allValidators() {
        return List.of(
                new DummySlackGetMessageActionValidator(),
                new DummySlackSendMessageActionValidator(),
                new DummySlackCreateChannelActionValidator(),
                new DummySlackInviteToChannelActionValidator(),
                new DummySlackArchiveChannelActionValidator()
        );
    }
}
