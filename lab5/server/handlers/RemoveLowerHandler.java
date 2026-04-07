package lab5.server.handlers;

import lab5.common.request.Request;
import lab5.common.response.Response;
import lab5.common.models.Ticket;
import lab5.server.managers.CollectionManager;

/**
 * Обработчик команды remove_lower.
 */
public class RemoveLowerHandler implements CommandHandler {
    private final CollectionManager collectionManager;

    public RemoveLowerHandler(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public Response handle(Request request) {
        Ticket threshold = request.getPayloadAs(Ticket.class);
        if (threshold == null) {
            return Response.error("Не передан Ticket для удаления меньших элементов.");
        }

        collectionManager.removeLower(threshold);
        return Response.success("Удалены элементы, меньшие заданного.");
    }
}
