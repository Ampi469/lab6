package itmo.programming.server.manager;

import itmo.programming.model.Ticket;
import itmo.programming.model.TicketType;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;
import java.util.stream.Collectors;

/**
 * Класс для взаимодействия с коллекцией.
 */
public class CollectionManager {
    private static final PriorityQueue<Ticket> collection = new PriorityQueue<>(
            Comparator.comparingDouble(Ticket::getSumPersonElement)
    );
    /**
     * Время инициализации коллекции.
     */
    public Date initTime = new Date();

    /**
     * Hash-словарь для быстрого доступа по ID к объектам модели.
     */
    private final HashMap<Long, Ticket> models = new HashMap<>();

    /**
     * Конструктор.
     */
    public CollectionManager() {
    }


    /**
     * Добавить элемент в коллекцию.
     *
     * @param ticket билет.
     */
    public void add(Ticket ticket) {
        if (isExist(ticket)) {
            return;
        }
        models.put(ticket.getId(), ticket);
        collection.add(ticket);
    }

    /**
     * Обновить по значению ID.
     *
     * @param id id.
     *
     * @param ticket билет.
     */
    public boolean updateById(Long id, Ticket ticket) {
        if (!isExist(ticket)) {
            return false;
        }
        collection.remove(findById(id));
        models.remove(id);
        models.put(id, ticket);
        collection.add(ticket);
        return true;
    }

    /**
     * Удалить по значению ID.
     *
     * @param id id.
     */
    public boolean removeById(Long id) {
        final var ticket = findById(id);
        if (ticket == null) {
            return false;
        }
        models.remove(ticket.getId());
        collection.remove(ticket);
        return true;
    }

    /**
     * Очистить коллекцию.
     */
    public boolean clear() {
        initTime = new Date();
        collection.clear();
        return true;
    }


    /**
     * Вывести первый элемент коллекции.
     */
    public Ticket firstElement() {
        return collection.peek();
    }

    /**
     * Метод для получения элементов коллекции в формате строки.
     */
    public String getCollectionAsString() {
        StringBuilder collectionString = new StringBuilder();
        if (!collection.isEmpty()) {
            for (Ticket object : collection) {
                collectionString.append(object);
                collectionString.append("\n");
            }
        } else {
            collectionString = new StringBuilder("Пусто!\n");
        }
        return collectionString.toString();
    }

    /**
     * Удалить все элементы, превышающие заданный.
     *
     * @param ticket билет.
     */
    public void removeLower(CollectionManager collectionManager, Ticket ticket) {
        for (Ticket t : collectionManager.getCollection()) {
            if (t.getSumPersonElement() > ticket.getSumPersonElement()) {
                collection.remove(t);
            }
        }
    }

    /**
     * Получить размер коллекции.
     */
    public long getCollectionSize() {
        return collection.size();
    }

    /**
     * Get max element by person.
     */
    public Ticket maxByPerson() {
        final PriorityQueue<Ticket> queue = new PriorityQueue<>(Comparator
                .comparingDouble(Ticket::getSumPersonElement).reversed());
        queue.addAll(getCollection());
        return queue.peek();
    }

    /**
     * Удалить все элементы, меньше, чем заданный.
     *
     * @param ticket билет.
     */
    public void removeGreater(CollectionManager collectionManager, Ticket ticket) {
        for (Ticket t : collectionManager.getCollection()) {
            if (t.getSumPersonElement() < ticket.getSumPersonElement()) {
                collection.remove(t);
            }
        }
    }

    /**
     * Вывести любой элемент из коллекции.
     * Значение поля coordinates которого является минимальным.
     */
    public Ticket minOfCoordinates() {
        final PriorityQueue<Ticket> queue = new PriorityQueue<>(Comparator
                .comparingLong(Ticket::getSumCoordinates));
        queue.addAll(getCollection());
        return queue.peek();
    }

    /**
     * Получить коллекцию.
     */
    public PriorityQueue<Ticket> getCollection() {
        return collection;
    }

    /**
     * Получение коллекции по ID.
     *
     * @param id id.
     */
    public Ticket findById(long id) {
        return models.get(id);
    }

    /**
     * Проверка существования элемента в коллекции.
     *
     * @param ticket билет.
     */
    public boolean isExist(Ticket ticket) {
        return ((ticket != null) && (findById(ticket.getId())) != null);
    }

    /**
     * Получить тип коллекции.
     */
    public String getTypeOfCollections() {
        return collection.getClass().getTypeName();
    }

    /**
     * Метод для получения элементов коллекции, отсортированных по типу и ID.
     *
     * @param manager менеджер коллекции
     *
     * @return отсортированный список билетов
     */
    public List<Ticket> getOrderedByType(CollectionManager manager) {
        final TicketType[] orderedTypes = {
            TicketType.VIP,
            TicketType.USUAL,
            TicketType.BUDGETARY,
            TicketType.CHEAP
        };

        final List<Ticket> tickets = new ArrayList<>(manager.getCollection());
        final List<Ticket> result = new ArrayList<>();

        for (TicketType type : orderedTypes) {
            final List<Ticket> typedTickets = tickets.stream()
                    .filter(ticket -> ticket.getTicketType() == type)
                    .sorted(Comparator.comparing(Ticket::getId))
                    .collect(Collectors.toList());

            result.addAll(typedTickets);
        }

        return result;
    }
}
