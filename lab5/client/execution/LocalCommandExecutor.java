package lab5.client.execution;

import lab5.client.input.ElementBuilder;
import lab5.common.request.Request;
import lab5.common.response.Response;
import lab5.server.dispatcher.RequestDispatcher;
import lab5.server.registry.CommandRegistry;
import lab5.server.managers.HistoryManager;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

/**
 * Выполняет команды из консоли и из скрипта.
 */
public class LocalCommandExecutor {
    private final CommandRegistry commandRegistry;
    private final RequestDispatcher dispatcher;
    private final ElementBuilder builder;
    private final HistoryManager historyManager;
    private final Set<String> openedScripts = new HashSet<>();

    public LocalCommandExecutor(CommandRegistry commandRegistry, RequestDispatcher dispatcher, ElementBuilder builder, HistoryManager historyManager) {
        this.commandRegistry = commandRegistry;
        this.dispatcher = dispatcher;
        this.builder = builder;
        this.historyManager = historyManager;
    }

    public boolean executeLine(String line) {
        if (line == null) {
            return true;
        }

        String trimmedLine = line.trim();
        if (trimmedLine.isEmpty()) {
            return true;
        }

        String[] parts = trimmedLine.split(" ", 2);
        String command = parts[0];
        String argument = parts.length > 1 ? parts[1] : "";

        if ("execute_script".equals(command)) {
            historyManager.add(command);
            return executeScript(argument);
        }

        if (!commandRegistry.contains(command)) {
            System.out.println("Неизвестная команда. Введите help.");
            return true;
        }

        historyManager.add(command);
        printResponse(dispatcher.dispatch(buildRequest(command, argument)));
        return !"exit".equals(command);
    }

    private Request buildRequest(String command, String argument) {
        switch (command) {
            case "insert":
                return new Request(command, argument, builder.build(System.currentTimeMillis()));
            case "update":
                long updateId = Long.parseLong(argument);
                return new Request(command, argument, builder.build(updateId));
            case "remove_lower":
                return new Request(command, argument, builder.build(0L));
            default:
                return new Request(command, argument);
        }
    }

    private boolean executeScript(String path) {
        if (path == null || path.isBlank()) {
            System.out.println("Файл скрипта не указан.");
            return true;
        }

        File file = new File(path.trim());
        if (!file.exists()) {
            System.out.println("Файл не найден.");
            return true;
        }

        String absolutePath = file.getAbsolutePath();
        if (openedScripts.contains(absolutePath)) {
            System.out.println("Ошибка: Обнаружена рекурсия в скрипте " + path);
            return true;
        }

        openedScripts.add(absolutePath);
        Scanner previousScanner = builder.getScanner();
        try (Scanner scriptScanner = new Scanner(file)) {
            builder.setScanner(scriptScanner);
            System.out.println("Выполнение скрипта " + path + "...");

            while (scriptScanner.hasNextLine()) {
                if (!executeLine(scriptScanner.nextLine())) {
                    return false;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Ошибка доступа.");
        } finally {
            builder.setScanner(previousScanner);
            openedScripts.remove(absolutePath);
        }

        return true;
    }

    private void printResponse(Response response) {
        String text = response.getDisplayText();
        if (!text.isBlank()) {
            System.out.println(text);
        }
    }
}
