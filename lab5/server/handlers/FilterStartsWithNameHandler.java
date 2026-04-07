package lab5.server.handlers;

import lab5.common.request.Request;
import lab5.common.response.Response;
import lab5.common.models.Ticket;
import lab5.server.managers.CollectionManager;

import java.util.stream.Collectors;

/**
 * Обработчик команды filter_starts_with_name.
 */
public class FilterStartsWithNameHandler implements CommandHandler {
    private final CollectionManager collectionManager;

    public FilterStartsWithNameHandler(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public Response handle(Request request) {
        String argument = request.getArgument();
        if (argument == null || argument.isBlank()) {
            return Response.error("Не указана строка для фильтрации.");
        }

        String payload = collectionManager.filterByPrefix(argument.trim()).stream()
                .map(Ticket::toString)
                .collect(Collectors.joining(System.lineSeparator()));
        return Response.success(payload);
    }
}
