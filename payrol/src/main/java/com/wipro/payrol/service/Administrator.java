package com.wipro.payrol.service;

import java.time.LocalDate;
import java.time.Month;
import java.time.format.TextStyle;
import java.util.Locale;

import com.wipro.payrol.bean.PayslipBean;
import com.wipro.payrol.dao.PayslipDAO;
import com.wipro.payrol.util.InvalidInputException;

public class Administrator {
	PayslipDAO payslipDAO;

	public String addPayslip(PayslipBean payslipBean) throws InvalidInputException {
		payslipDAO = new PayslipDAO();
		if (payslipBean != null && payslipBean.getEmpID() != null && payslipBean.getMonth() != null
				&& payslipBean.getYear() != null && payslipBean.getBasic() != 0 && payslipBean.getCommutation() != 0
				&& payslipBean.getHrAllowance() != 0 && !(payslipBean.getEmpID().trim().isEmpty())
				&& !(payslipBean.getMonth().trim().isEmpty()) && !(payslipBean.getYear().trim().isEmpty())) {
			String systemMonth = LocalDate.now().getMonth().getDisplayName(TextStyle.SHORT, Locale.ENGLISH);
			String month = payslipBean.getMonth();
			int systemYear = LocalDate.now().getYear();
			int year = Integer.parseInt(payslipBean.getYear().trim());
			if (systemMonth.equalsIgnoreCase(month) && systemYear == year) {
				if (!(payslipDAO.payslipExists(payslipBean.getEmpID(), payslipBean.getMonth(),
						payslipBean.getYear()))) {
					payslipBean.setProvidentFund(0.12 * payslipBean.getBasic());
					if (payslipBean.getBasic() > 84000) {
						payslipBean.setIncomeTax(30);
					} else if (payslipBean.getBasic() > 42000) {
						payslipBean.setIncomeTax(20);
					} else if (payslipBean.getBasic() > 21000) {
						payslipBean.setIncomeTax(10);
					} else if (payslipBean.getBasic() > 0) {
						payslipBean.setIncomeTax(0);
					}
					payslipBean.setTotalSalary(payslipBean.getBasic() + payslipBean.getCommutation()
							+ payslipBean.getHrAllowance() + payslipBean.getProvidentFund());
					payslipBean.setPayableAmount(
							payslipBean.getTotalSalary() - payslipBean.getIncomeTax() - payslipBean.getProvidentFund());
					return payslipDAO.createPayslip(payslipBean);
				} else {
					return "ALREADY EXISTS";
				}
			} else {
				return "INVALID MONTH OR YEAR";
			}
		} else {
			throw new InvalidInputException();
		}
	}

	public PayslipBean viewPayslip(String empID, String month, String year) {
		payslipDAO = new PayslipDAO();
		return payslipDAO.fetchPayslip(empID, month, year);
	}
}