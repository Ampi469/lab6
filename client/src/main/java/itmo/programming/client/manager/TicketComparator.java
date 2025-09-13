package itmo.programming.client.manager;

import itmo.programming.model.Ticket;
import java.io.Serializable;
import java.util.Comparator;

/**
 * Компаратор для сравнения билетов по сумме персональных элементов.
 */
public class TicketComparator implements Comparator<Ticket>, Serializable {
    private static final long serialVersionUID = 1L;

    /** Сравнивает два билета по сумме персональных элементов.
     *
     * @param t1 первый билет.
     * @param t2 второй билет.
     * @return отрицательное число, если сумма персональных элементов первого билета меньше второго,
     *         положительное число, если больше, и ноль, если равны.
     */
    @Override
    public int compare(Ticket t1, Ticket t2) {
        return Double.compare(t1.getSumPersonElement(), t2.getSumPersonElement());
    }
}
