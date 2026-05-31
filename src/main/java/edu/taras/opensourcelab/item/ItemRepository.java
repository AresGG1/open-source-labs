package edu.taras.opensourcelab.item;

/**
 * @author taras
 * @version 1.0
 * @project open-source-lab
 * @class ItemRepository
 * @since 31.05.2026
 */

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemRepository extends MongoRepository<Item, String> {
}
