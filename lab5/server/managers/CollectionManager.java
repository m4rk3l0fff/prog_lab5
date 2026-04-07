package lab5.server.managers;

import lab5.common.models.Ticket;
import lab5.common.models.TicketType;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Класс для управления коллекцией LinkedHashMap.
 */
public class CollectionManager {
    private LinkedHashMap<Long, Ticket> collection = new LinkedHashMap<>();
    private final LocalDateTime initializationDate = LocalDateTime.now();

    /**
     * Добавляет элемент в коллекцию.
     */
    public void insert(Long key, Ticket ticket) { collection.put(key, ticket); }

    /**
     * Очищает коллекцию.
     */
    public void clear() { collection.clear(); }

    /**
     * Удаляет элемент по ключу.
     */
    public void remove(Long key) { collection.remove(key); }

    /**
     * Возвращает информацию о коллекции.
     */
    public String getInfo() {
        return "Тип: LinkedHashMap, Дата инициализации: " + initializationDate + ", Количество элементов: " + collection.size();
    }

    public LinkedHashMap<Long, Ticket> getMap() { return collection; }

    /**
     * Удаляет все элементы, которые меньше заданного (по цене).
     */
    public void removeLower(Ticket threshold) {
        collection.entrySet().removeIf(entry -> entry.getValue().compareTo(threshold) < 0);
    }

    /**
     * Удаляет один элемент, значение поля event которого эквивалентно заданному.
     */
    public void removeAnyByEvent(String eventName) {
        Long keyToRemove = null;
        for (Map.Entry<Long, Ticket> entry : collection.entrySet()) {
            if (entry.getValue().getEvent() != null && entry.getValue().getEvent().getName().equals(eventName)) {
                keyToRemove = entry.getKey();
                break;
            }
        }
        if (keyToRemove != null) collection.remove(keyToRemove);
    }

    /**
     * Фильтрует элементы по началу имени.
     */
    public List<Ticket> filterByPrefix(String prefix) {
        return collection.values().stream()
                .filter(t -> t.getName().startsWith(prefix))
                .collect(Collectors.toList());
    }

    /**
     * Возвращает список цен всех элементов в порядке возрастания.
     */
    public List<Float> getSortedPrices() {
        return collection.values().stream()
                .map(Ticket::getPrice)
                .sorted()
                .collect(Collectors.toList());
    }

    /**
     * Обновляет значение элемента коллекции, id которого равен заданному.
     */
    public boolean update(Long id, Ticket newTicket) {
        for (Map.Entry<Long, Ticket> entry : collection.entrySet()) {
            if (entry.getValue().getId().equals(id)) {
                collection.put(entry.getKey(), newTicket);
                return true;
            }
        }
        return false;
    }
    /**
     * Удаляет элементы, ключ которых меньше заданного.
     */
    public void removeLowerKey(Long key) {
        collection.keySet().removeIf(k -> k < key);
    }

    /**
     * Удаляет все элементы с указанным типом.
     */
    public void removeAllByType(TicketType type) {
        collection.values().removeIf(t -> t.getType() == type);
    }
}
