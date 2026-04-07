package lab5.server.handlers;

import lab5.common.request.Request;
import lab5.common.response.Response;
import lab5.server.managers.CollectionManager;
import lab5.server.managers.FileManager;

/**
 * Обработчик команды save.
 */
public class SaveHandler implements CommandHandler {
    private final CollectionManager collectionManager;
    private final FileManager fileManager;

    public SaveHandler(CollectionManager collectionManager, FileManager fileManager) {
        this.collectionManager = collectionManager;
        this.fileManager = fileManager;
    }

    @Override
    public Response handle(Request request) {
        String message = fileManager.saveCollectionAndGetMessage(collectionManager);
        if (message.startsWith("Ошибка")) {
            return Response.error(message);
        }
        return Response.success(message);
    }
}
