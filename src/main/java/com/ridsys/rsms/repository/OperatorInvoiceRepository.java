package com.ridsys.rsms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ridsys.rsms.models.OperatorInvoice;
@Repository
public interface OperatorInvoiceRepository extends JpaRepository<OperatorInvoice, Long>{

	@Query(nativeQuery = true)
	List<OperatorInvoice>getOperatorInvoiceByMonthAndDate(int month,int year);
	
	@Query(value="SELECT CASE WHEN DATE(NOW()) > DATE(invoice_date) THEN 1 ELSE 0 END AS monthdiff FROM operator_invoice WHERE extra1 = 'GST' ORDER BY id DESC LIMIT 1",nativeQuery = true)
	Integer checkInvoiceDate();
	
	@Query(value="select coalesce(max(invoice_no),0) as count from operator_invoice where  extra1='GST' ",nativeQuery = true)
	Long getMaxBillNo();
	
	@Query(value="select coalesce(max(invoice_no),0) as count from operator_invoice where  month(invoice_date)=:month and extra1='GST'",nativeQuery = true)
	Long getMaxBillByMonth(int month);
	
	@Query(value="select coalesce(max(invoice_no),0) as count  from operator_invoice where month(invoice_date)>= 4  and year(invoice_date)=:year and extra1='GST'",nativeQuery = true)
	Long getMaxBillByYear(int year);
	
	@Query(value="select coalesce(count(id),0) as count from operator_invoice where month(invoice_date)=:month and year(invoice_date)=:year and extra1='GST' and operator_id=:operatorid",nativeQuery = true)
	Integer checkReportByOperatorIdMonthAndYear(int operatorid,int month,int year);
	
}
