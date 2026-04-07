package lab5.server.handlers;

import lab5.common.request.Request;
import lab5.common.response.Response;

/**
 * Контракт обработчика команды.
 */
public interface CommandHandler {
    Response handle(Request request);
}
