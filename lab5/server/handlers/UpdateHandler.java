package lab5.server.handlers;

import lab5.common.request.Request;
import lab5.common.response.Response;
import lab5.common.models.Ticket;
import lab5.server.managers.CollectionManager;

/**
 * Обработчик команды update.
 */
public class UpdateHandler implements CommandHandler {
    private final CollectionManager collectionManager;

    public UpdateHandler(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public Response handle(Request request) {
        String argument = request.getArgument();
        if (argument == null || argument.isBlank()) {
            return Response.error("Не указан ID для обновления.");
        }

        Ticket ticket = request.getPayloadAs(Ticket.class);
        if (ticket == null) {
            return Response.error("Не передан Ticket для обновления.");
        }

        try {
            Long id = Long.parseLong(argument.trim());
            if (collectionManager.update(id, ticket)) {
                return Response.success("Элемент успешно обновлен.");
            }
            return Response.error("Элемент с таким ID не найден.");
        } catch (NumberFormatException e) {
            return Response.error("ID должен быть числом типа long.");
        }
    }
}
