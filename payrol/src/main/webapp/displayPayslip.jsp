<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="com.wipro.payrol.bean.PayslipBean" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<% String message = (String)request.getAttribute("message");
PayslipBean _payrollBean = (PayslipBean) request.getAttribute("payroll");
if(message != null) { %>
<h3><%= message %></h3>
<% } else { %>
<table border="1">
<tr>
<td>Employee ID</td>
<td>Month</td>
<td>Year</td>
<td>Basic Salary</td>
<td>Commutation</td>
<td>HR Allowance</td>
<td>Provident Fund</td>
<td>Total Salary</td>
<td>Income Tax </td>
<td>Payable Amount</td>
</tr>
<tr>
<td><%= _payrollBean.getEmpID() %></td>
<td><%=_payrollBean.getMonth() %></td>
<td><%=_payrollBean.getYear() %></td>
<td><%=_payrollBean.getBasic() %></td>
<td><%=_payrollBean.getCommutation() %></td>
<td><%=_payrollBean.getHrAllowance() %></td>
<td><%=_payrollBean.getProvidentFund() %></td>
<td><%=_payrollBean.getTotalSalary() %></td>
<td><%=_payrollBean.getIncomeTax() %></td>
<td><%=_payrollBean.getPayableAmount() %></td>
</tr>
<% } %>
</table>
</body>
</html>