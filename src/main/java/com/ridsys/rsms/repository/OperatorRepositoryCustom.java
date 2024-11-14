package com.ridsys.rsms.repository;

import java.util.List;

import com.ridsys.rsms.models.Operator;

public interface OperatorRepositoryCustom {
	List<Operator> getDistributorListNotIndOpList(List<Integer> oplist);
}
