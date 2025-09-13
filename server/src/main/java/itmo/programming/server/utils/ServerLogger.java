package itmo.programming.server.utils;

import ch.qos.logback.classic.Level;
import itmo.programming.network.requests.CommandName;
import itmo.programming.network.requests.Request;
import itmo.programming.network.responses.Response;
import java.net.SocketAddress;
import org.slf4j.LoggerFactory;

/**
 * Утилита для логирования работы сервера.
 */
public class ServerLogger {
    private static SocketAddress clientAddress;
    private static final ch.qos.logback.classic.Logger logger =
            (ch.qos.logback.classic.Logger) LoggerFactory.getLogger("itmo.programming.server");

    /**
     * Конструктор.
     */
    public ServerLogger() {
    }


    /**
     * Логирование запуска сервера.
     *
     * @param port порт сервера
     */
    public static void logServerStart(int port) {
        logger.info("Сервер запущен на порту: {}", port);
    }

    /**
     * Логирование информационного сообщения.
     *
     * @param message сообщение
     */
    public static void logInfo(String message) {
        logger.error("{}", message);
    }

    /**
     * Логирование ошибки.
     *
     * @param message сообщение об ошибке
     */
    public static void logError(String message) {
        logger.error("Ошибка: {}", message);
    }

    /**
     * Логирование ошибки с исключением.
     *
     * @param message   сообщение об ошибке
     * @param throwable исключение
     */
    public static void logError(String message, Throwable throwable) {
        logger.error("Ошибка: {} - {}", message, throwable.getMessage(), throwable);
    }

    /**
     * Логирование остановки сервера.
     */
    public static void logServerStop() {
        logger.info("Сервер остановлен");
    }

    /**
     * Логирование нового подключения клиента.
     *
     * @param clientAddress адрес клиента
     */
    public static void logNewConnection(SocketAddress clientAddress) {
        logger.debug("Новое подключение от: {}", clientAddress);
    }

    /**
     * Логирование полученного запроса.
     *
     * @param request запрос
     */
    public static void logRequestReceived(Request request) {
        logger.info("Получен запрос: {} от {}", request.getCommandName(), clientAddress);
        logger.debug("Детали запроса: {}", request);
    }

    /**
     * Логирование отправленного ответа.
     *
     * @param response ответ
     */
    public static void logResponseSent(Response response) {
        logger.info("Отправлен ответ: {} клиенту {}",
                response.getStatus(), clientAddress);
        logger.debug("Детали ответа: {}", response.getMessage());
    }

    /**
     * Логирование выполнения команды.
     *
     * @param commandName   имя команды
     * @param executionTime время выполнения в миллисекундах
     */
    public static void logCommandExecution(CommandName commandName, long executionTime) {
        logger.debug("Команда {} выполнена за {} мс", commandName, executionTime);
    }

    /**
     * Логирование предупреждения.
     *
     * @param message сообщение
     */
    public static void logWarning(String message) {
        logger.warn("Предупреждение: {}", message);
    }

    /**
     * Установка уровня логирования.
     *
     * @param level уровень логирования
     */
    public static void setLogLevel(Level level) {
        logger.setLevel(level);
        logger.info("Уровень логирования установлен на: {}", level);
    }


    /**
     * Получение адреса клиента.
     */
    public static SocketAddress getClientAddress() {
        return clientAddress;
    }

    /**
     * Установка адреса клиента.
     */
    public static void setClientAddress(SocketAddress clientAddress) {
        ServerLogger.clientAddress = clientAddress;
    }
}
