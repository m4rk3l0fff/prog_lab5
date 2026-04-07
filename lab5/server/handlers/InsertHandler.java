package lab5.server.handlers;

import lab5.common.request.Request;
import lab5.common.response.Response;
import lab5.common.models.Ticket;
import lab5.server.managers.CollectionManager;

/**
 * Обработчик команды insert.
 */
public class InsertHandler implements CommandHandler {
    private final CollectionManager collectionManager;

    public InsertHandler(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public Response handle(Request request) {
        String argument = request.getArgument();
        if (argument == null || argument.isBlank()) {
            return Response.error("Не указан ключ для вставки.");
        }

        Ticket ticket = request.getPayloadAs(Ticket.class);
        if (ticket == null) {
            return Response.error("Не передан Ticket для вставки.");
        }

        try {
            Long key = Long.parseLong(argument.trim());
            collectionManager.insert(key, ticket);
            return Response.success("Элемент с ключом " + key + " успешно добавлен.");
        } catch (NumberFormatException e) {
            return Response.error("Ключ должен быть числом типа long.");
        }
    }
}
