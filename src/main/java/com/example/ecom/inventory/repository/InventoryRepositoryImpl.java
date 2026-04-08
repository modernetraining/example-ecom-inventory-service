package com.example.ecom.inventory.repository;

import com.example.ecom.inventory.model.Inventory;
import com.example.ecom.inventory.model.QInventory;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import org.springframework.stereotype.Repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Repository
public class InventoryRepositoryImpl implements InventoryRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Inventory> findInventoryByProductId(String productId) {
        QInventory qInventory = QInventory.inventory;
        JPAQueryFactory queryFactory = new JPAQueryFactory(entityManager);

        return queryFactory.selectFrom(qInventory)
                .where(qInventory.productId.eq(productId))
                .fetch();
    }
}
