package lab5.server.handlers;

import lab5.common.request.Request;
import lab5.common.response.Response;

/**
 * Обработчик команды exit.
 */
public class ExitHandler implements CommandHandler {
    @Override
    public Response handle(Request request) {
        return Response.success("Завершение работы программы.");
    }
}
