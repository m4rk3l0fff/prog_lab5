package lab5.server.dispatcher;

import lab5.common.request.Request;
import lab5.common.response.Response;
import lab5.server.handlers.CommandHandler;
import lab5.server.registry.CommandRegistry;

/**
 * Диспетчер запросов, который находит обработчик команды в реестре.
 */
public class RequestDispatcher {
    private final CommandRegistry commandRegistry;

    public RequestDispatcher(CommandRegistry commandRegistry) {
        this.commandRegistry = commandRegistry;
    }

    public Response dispatch(Request request) {
        if (request == null || request.getCommandName() == null || request.getCommandName().isBlank()) {
            return Response.error("Имя команды не указано.");
        }

        CommandHandler handler = commandRegistry.getHandler(request.getCommandName());
        if (handler == null) {
            return Response.error("Обработчик для команды не найден: " + request.getCommandName());
        }

        return handler.handle(request);
    }
}
