package com.wipro.payrol.servlets;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.wipro.payrol.bean.PayslipBean;
import com.wipro.payrol.service.Administrator;
import com.wipro.payrol.util.InvalidInputException;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	Administrator administrator;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String operation = request.getParameter("operation");
		if (operation.equalsIgnoreCase("generate")) {
			try {
				String result = generatePayslip(request);
				if ("SUCCESS".equalsIgnoreCase(result)) {
					response.sendRedirect("success.html");
					return;
				} else {
					response.sendRedirect("error.html");
					return;
				}
			} catch (InvalidInputException e) {
				e.printStackTrace();
				response.sendRedirect("error.html");
				return;
			}
		} else {
			PayslipBean _payslipBean = viewPayslip(request);
			if (_payslipBean == null) {
				request.setAttribute("message", "No matching records exists! Please try again!");
			} else {
				request.setAttribute("payroll", _payslipBean);
			}
			RequestDispatcher rd = request.getRequestDispatcher("/displayPayslip.jsp");
			rd.forward(request, response);
		}
	}

	public String generatePayslip(HttpServletRequest request) throws InvalidInputException {
		administrator = new Administrator();
		PayslipBean _payslipBean = new PayslipBean();
		_payslipBean.setEmpID(request.getParameter("empid"));
		_payslipBean.setMonth(request.getParameter("month"));
		_payslipBean.setYear(request.getParameter("year"));
		_payslipBean.setCommutation(Double.parseDouble(request.getParameter("commutation")));
		_payslipBean.setBasic(Double.parseDouble(request.getParameter("dharshini")));
		_payslipBean.setHrAllowance(Double.parseDouble(request.getParameter("hr")));
		return administrator.addPayslip(_payslipBean);
	}

	public PayslipBean viewPayslip(HttpServletRequest request) {
		administrator = new Administrator();
		String empID = request.getParameter("empid");
		String month = request.getParameter("month");
		String year = request.getParameter("year");
		return administrator.viewPayslip(empID, month, year);
	}

}
