package com.wipro.payrol.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.wipro.payrol.bean.PayslipBean;
import com.wipro.payrol.util.HibernateUtil;

public class PayslipDAO {
	public String createPayslip(PayslipBean payslipBean) {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			Transaction tx = null;
			try {
				tx = session.beginTransaction();
				session.persist(payslipBean);
				tx.commit();
				return "SUCCESS";
			} catch (Exception e) {
				tx.rollback();
				return "FAIL";
			}
		}
	}

	public PayslipBean fetchPayslip(String empID, String month, String year) {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			return session.get(PayslipBean.class, empID);
		}
	}

	public boolean payslipExists(String empID, String month, String year) {
		PayslipBean _payslipBean = fetchPayslip(empID, month, year);
		if (_payslipBean != null) {
			return true;
		}
		return false;
	}
}
