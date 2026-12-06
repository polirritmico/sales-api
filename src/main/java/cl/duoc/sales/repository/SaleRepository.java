/*
 * Copyright © 2026 DuocUC FullStack 1
 * Eduardo Bray
 * Rodrigo Callealta
 * Fernando Villalobos
 */
package cl.duoc.sales.repository;

import cl.duoc.sales.model.Sale;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SaleRepository extends JpaRepository<Sale, Long> {
    List<Sale> findAllByDeletedAtIsNull();

    List<Sale> findByCustomerIdAndDeletedAtIsNullOrderByIdDesc(Long customerId);

    default List<Sale> findAllActive() {
        return findAllByDeletedAtIsNull();
    }
}
