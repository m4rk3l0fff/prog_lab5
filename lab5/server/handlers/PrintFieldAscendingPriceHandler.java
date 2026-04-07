package lab5.server.handlers;

import lab5.common.request.Request;
import lab5.common.response.Response;
import lab5.server.managers.CollectionManager;

import java.util.stream.Collectors;

/**
 * Обработчик команды print_field_ascending_price.
 */
public class PrintFieldAscendingPriceHandler implements CommandHandler {
    private final CollectionManager collectionManager;

    public PrintFieldAscendingPriceHandler(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public Response handle(Request request) {
        String payload = collectionManager.getSortedPrices().stream()
                .map(String::valueOf)
                .collect(Collectors.joining(System.lineSeparator()));
        return Response.success(payload);
    }
}
