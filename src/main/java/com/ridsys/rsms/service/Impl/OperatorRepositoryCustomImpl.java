package com.ridsys.rsms.service.Impl;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.Operator;
import com.ridsys.rsms.repository.OperatorRepositoryCustom;

@Repository
public class OperatorRepositoryCustomImpl implements OperatorRepositoryCustom {
	@Autowired
    private EntityManager entityManager;
	
	@Override
    public List<Operator> getDistributorListNotIndOpList(List<Integer> oplist) {
        if (oplist == null || oplist.isEmpty()) {
            return null; // Return an empty list if oplist is empty
        }

        // Build the SQL query dynamically
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT Operator_ID AS operatorid, Operator_Name AS operatorname ")
           .append("FROM operator ")
           .append("WHERE Isactive = 'true' AND Operator_ID NOT IN (");

        // Add placeholders
        for (int i = 0; i < oplist.size(); i++) {
            sql.append("?").append(i + 1);
            if (i < oplist.size() - 1) {
                sql.append(", ");
            }
        }
        sql.append(") AND isDistributor = false");

        Query query = entityManager.createNativeQuery(sql.toString(), Operator.class);

        // Bind parameters
        for (int i = 0; i < oplist.size(); i++) {
            query.setParameter(i + 1, oplist.get(i));
        }

        return query.getResultList();
    }
}
