package lab5.server.handlers;

import lab5.common.request.Request;
import lab5.common.response.Response;
import lab5.server.managers.CollectionManager;

/**
 * Обработчик команды info.
 */
public class InfoHandler implements CommandHandler {
    private final CollectionManager collectionManager;

    public InfoHandler(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public Response handle(Request request) {
        return Response.success(collectionManager.getInfo());
    }
}
