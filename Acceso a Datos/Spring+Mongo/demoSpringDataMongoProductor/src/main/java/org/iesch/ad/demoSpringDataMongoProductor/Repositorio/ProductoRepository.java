package org.iesch.ad.demoSpringDataMongoProductor.Repositorio;

import org.iesch.ad.demoSpringDataMongoProductor.modelos.Producto;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends MongoRepository<Producto, String> {
}