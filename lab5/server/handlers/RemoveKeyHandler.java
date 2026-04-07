package lab5.server.handlers;

import lab5.common.request.Request;
import lab5.common.response.Response;
import lab5.server.managers.CollectionManager;

/**
 * Обработчик команды remove_key.
 */
public class RemoveKeyHandler implements CommandHandler {
    private final CollectionManager collectionManager;

    public RemoveKeyHandler(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public Response handle(Request request) {
        String argument = request.getArgument();
        if (argument == null || argument.isBlank()) {
            return Response.error("Не указан ключ для удаления.");
        }

        try {
            Long key = Long.parseLong(argument.trim());
            collectionManager.remove(key);
            return Response.success("Элемент с ключом " + key + " удален.");
        } catch (NumberFormatException e) {
            return Response.error("Ключ должен быть числом типа long.");
        }
    }
}
