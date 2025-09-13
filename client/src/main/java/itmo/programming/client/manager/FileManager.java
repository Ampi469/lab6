package itmo.programming.client.manager;

import java.io.File;

/**
 * Class for file management.
 */
public class FileManager {
    /**
     * Method for checking file.
     *
     * @param file file.
     *
     * @param console console.
     */
    public boolean canReadFile(File file, ConsoleManager console) {
        if (!file.exists()) {
            console.printErr("Файл не найден");
            return false;
        }
        if (!file.canRead()) {
            console.printErr("Файл не может быть прочитан");
            return false;
        }
        if (file.isHidden()) {
            console.printErr("Файл скрыт");
            return false;
        }
        if (!file.isFile()) {
            console.printErr("Это не файл");
            return false;
        }
        return true;
    }
}
