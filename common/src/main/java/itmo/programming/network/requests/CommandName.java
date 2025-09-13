package itmo.programming.network.requests;

import java.io.Serializable;

/**
 * Перечисление всех поддерживаемых команд.
 */
public enum CommandName implements Serializable {
    ADD,
    HELP,
    INFO,
    SHOW,
    FIRST_ELEMENT,
    UPDATE,
    REMOVE_BY_ID,
    CLEAR,
    EXECUTE_SCRIPT,
    EXIT,
    MAX_PERSON,
    MIN_COORDINATES,
    ORDER_TYPE,
    REMOVE_LOWER,
    COUNT_BY_TYPE,
    FIND_BY_ID,
    SAVE,
    REMOVE_GREATER;

    /**
     * Преобразует строку в значение enum (регистронезависимо).
     *
     * @param name строковое представление команды
     * @return значение CommandName или null, если не найдено
     */
    public static CommandName fromString(String name) {
        if (name == null || name.isBlank()) {
            return null;
        }
        try {
            return CommandName.valueOf(name.toUpperCase().trim());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
