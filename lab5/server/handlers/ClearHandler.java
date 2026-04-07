package lab5.server.handlers;

import lab5.common.request.Request;
import lab5.common.response.Response;
import lab5.server.managers.CollectionManager;

/**
 * Обработчик команды clear.
 */
public class ClearHandler implements CommandHandler {
    private final CollectionManager collectionManager;

    public ClearHandler(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public Response handle(Request request) {
        collectionManager.clear();
        return Response.success("Коллекция очищена.");
    }
}
