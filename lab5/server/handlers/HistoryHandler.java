package lab5.server.handlers;

import lab5.common.request.Request;
import lab5.common.response.Response;
import lab5.server.managers.HistoryManager;

import java.util.stream.Collectors;

public class HistoryHandler implements CommandHandler {
    private final HistoryManager historyManager;

    public HistoryHandler(HistoryManager historyManager) {
        this.historyManager = historyManager;
    }

    @Override
    public Response handle(Request request) {
        String history = historyManager.getHistory().stream()
                .collect(Collectors.joining(System.lineSeparator()));
        if (history.isBlank()) {
            return Response.success("История команд пуста.");
        }
        return Response.success(history);
    }
}
