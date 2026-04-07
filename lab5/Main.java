package lab5;

import lab5.client.execution.LocalCommandExecutor;
import lab5.client.input.ElementBuilder;
import lab5.server.dispatcher.RequestDispatcher;
import lab5.server.handlers.ClearHandler;
import lab5.server.handlers.ExitHandler;
import lab5.server.handlers.FilterStartsWithNameHandler;
import lab5.server.handlers.HelpHandler;
import lab5.server.handlers.HistoryHandler;
import lab5.server.handlers.InfoHandler;
import lab5.server.handlers.InsertHandler;
import lab5.server.handlers.PrintFieldAscendingPriceHandler;
import lab5.server.handlers.RemoveAnyByEventHandler;
import lab5.server.handlers.RemoveAllByTypeHandler;
import lab5.server.handlers.RemoveKeyHandler;
import lab5.server.handlers.RemoveLowerHandler;
import lab5.server.handlers.SaveHandler;
import lab5.server.handlers.ShowHandler;
import lab5.server.handlers.UpdateHandler;
import lab5.server.managers.CollectionManager;
import lab5.server.managers.FileManager;
import lab5.server.managers.HistoryManager;
import lab5.server.registry.CommandRegistry;

import java.util.Scanner;

/**
 * Точка входа локального приложения.
 */
public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            CollectionManager collectionManager = new CollectionManager();
            FileManager fileManager = new FileManager("LAB_PATH");
            HistoryManager historyManager = new HistoryManager();
            fileManager.loadCollection(collectionManager);

            CommandRegistry registry = buildCommandRegistry(collectionManager, fileManager, historyManager);
            RequestDispatcher dispatcher = new RequestDispatcher(registry);
            LocalCommandExecutor executor = new LocalCommandExecutor(registry, dispatcher, new ElementBuilder(scanner), historyManager);

            boolean running = true;
            while (running) {
                System.out.print("> ");
                if (!scanner.hasNextLine()) {
                    break;
                }

                String line = scanner.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }

                try {
                    running = executor.executeLine(line);
                } catch (Exception e) {
                    System.out.println("Ошибка: " + e.getMessage());
                }
            }
        }
    }

    private static CommandRegistry buildCommandRegistry(CollectionManager cm, FileManager fm, HistoryManager historyManager) {
        CommandRegistry commandRegistry = new CommandRegistry();
        commandRegistry.register("help", new HelpHandler());
        commandRegistry.register("info", new InfoHandler(cm));
        commandRegistry.register("show", new ShowHandler(cm));
        commandRegistry.register("clear", new ClearHandler(cm));
        commandRegistry.register("remove_key", new RemoveKeyHandler(cm));
        commandRegistry.register("print_field_ascending_price", new PrintFieldAscendingPriceHandler(cm));
        commandRegistry.register("filter_starts_with_name", new FilterStartsWithNameHandler(cm));
        commandRegistry.register("remove_any_by_event", new RemoveAnyByEventHandler(cm));
        commandRegistry.register("remove_all_by_type", new RemoveAllByTypeHandler(cm));
        commandRegistry.register("save", new SaveHandler(cm, fm));
        commandRegistry.register("history", new HistoryHandler(historyManager));
        commandRegistry.register("exit", new ExitHandler());
        commandRegistry.register("insert", new InsertHandler(cm));
        commandRegistry.register("update", new UpdateHandler(cm));
        commandRegistry.register("remove_lower", new RemoveLowerHandler(cm));
        return commandRegistry;
    }
}
