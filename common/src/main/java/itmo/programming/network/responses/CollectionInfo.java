package itmo.programming.network.responses;

import itmo.programming.model.Ticket;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;

/**
 * Информация о коллекции.
 */
public class CollectionInfo implements Serializable {
    private final Date initTime;
    private final String collectionType;
    private final long size;
    private final ArrayList<Ticket> collection;

    /**
     * Constructor.
     *
     * @param initTime       время инициализации.
     * @param collectionType тип коллекции.
     * @param size           размер коллекции.
     * @param collection     сама коллекция.
     */
    public CollectionInfo(Date initTime, String collectionType, long size,
                          ArrayList<Ticket> collection) {
        this.initTime = initTime;
        this.collectionType = collectionType;
        this.size = size;
        this.collection = collection;
    }

    /**
     * Getters.
     */
    public Date getInitTime() {
        return initTime;
    }

    /**
     * Get collection type.
     *
     * @return collection type.
     */
    public String getCollectionType() {
        return collectionType;
    }

    /**
     * Get size.
     *
     * @return size.
     */
    public long getSize() {
        return size;
    }

    /**
     * Get collection.
     *
     * @return collection.
     */
    public ArrayList<Ticket> getCollection() {
        return collection;
    }
}
