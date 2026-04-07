package lab5.common.request;

import java.io.Serializable;

/**
 * Базовый объект запроса для будущей диспетчеризации команд.
 */
public class Request implements Serializable {
    private final String commandName;
    private final String argument;
    private final Object payload;

    public Request(String commandName) {
        this(commandName, "", null);
    }

    public Request(String commandName, String argument) {
        this(commandName, argument, null);
    }

    public Request(String commandName, String argument, Object payload) {
        this.commandName = commandName;
        this.argument = argument;
        this.payload = payload;
    }

    public String getCommandName() {
        return commandName;
    }

    public String getArgument() {
        return argument;
    }

    public Object getPayload() {
        return payload;
    }

    public <T> T getPayloadAs(Class<T> payloadType) {
        if (payload == null) {
            return null;
        }
        if (!payloadType.isInstance(payload)) {
            throw new IllegalStateException("Payload имеет неподходящий тип: " + payload.getClass().getSimpleName());
        }
        return payloadType.cast(payload);
    }
}
