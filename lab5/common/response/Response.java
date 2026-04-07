package lab5.common.response;

import java.io.Serializable;

/**
 * Базовый объект ответа для будущей серверной обработки.
 */
public class Response implements Serializable {
    private final ResponseStatus status;
    private final String message;
    private final Object payload;

    public Response(ResponseStatus status, String message) {
        this(status, message, null);
    }

    public Response(ResponseStatus status, String message, Object payload) {
        this.status = status;
        this.message = message;
        this.payload = payload;
    }

    public static Response success(String message) {
        return new Response(ResponseStatus.SUCCESS, message);
    }

    public static Response success(String message, Object payload) {
        return new Response(ResponseStatus.SUCCESS, message, payload);
    }

    public static Response error(String message) {
        return new Response(ResponseStatus.ERROR, message);
    }

    public ResponseStatus getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public Object getPayload() {
        return payload;
    }

    public String getDisplayText() {
        boolean hasMessage = message != null && !message.isBlank();
        boolean stringPayload = payload instanceof String && !((String) payload).isBlank();

        if (hasMessage && stringPayload) {
            return message + System.lineSeparator() + payload;
        }
        if (hasMessage) {
            return message;
        }
        if (stringPayload) {
            return (String) payload;
        }
        return "";
    }
}
