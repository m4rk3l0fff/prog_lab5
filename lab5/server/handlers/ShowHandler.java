package lab5.server.handlers;

import lab5.common.request.Request;
import lab5.common.response.Response;
import lab5.common.models.Ticket;
import lab5.server.managers.CollectionManager;

import java.util.stream.Collectors;

/**
 * Обработчик команды show.
 */
public class ShowHandler implements CommandHandler {
    private final CollectionManager collectionManager;

    public ShowHandler(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public Response handle(Request request) {
        String payload = collectionManager.getMap().values().stream()
                .map(Ticket::toString)
                .collect(Collectors.joining(System.lineSeparator()));
        return Response.success(payload);
    }
}
