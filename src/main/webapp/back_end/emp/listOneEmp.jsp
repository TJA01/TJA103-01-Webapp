<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.emp.model.*"%>
<%-- 此頁暫練習採用 Script 的寫法取值 --%>

<%
CouponVO couponVO = (CouponVO) request.getAttribute("couponVO"); //EmpServlet.java(Concroller), 存入req的empVO物件
%>

<html>
<head>
<title>員工資料 - listOneEmp.jsp</title>

<style>
table#table-1 {
	background-color: #CCCCFF;
	border: 2px solid black;
	text-align: center;
}

table#table-1 h4 {
	color: red;
	display: block;
	margin-bottom: 1px;
}

h4 {
	color: blue;
	display: inline;
}
</style>

<style>
table {
	width: 600px;
	background-color: white;
	margin-top: 5px;
	margin-bottom: 5px;
}

table, th, td {
	border: 1px solid #CCCCFF;
}

th, td {
	padding: 5px;
	text-align: center;
}
</style>

</head>
<body bgcolor='white'>

	<h4>此頁暫練習採用 Script 的寫法取值:</h4>
	<table id="table-1">
		<tr>
			<td>
				<h3>員工資料 - listOneEmp.jsp</h3>
				<h4>
					<a
						href="<%=request.getContextPath()%>/back_end/emp/select_page.jsp"><img
						src="<%=request.getContextPath()%>/resources/images/back1.gif" width="100"
						height="32" border="0">回首頁</a>
				</h4>
			</td>
		</tr>
	</table>

	<table>
		<tr>
			<th>優惠券編號</th>
			<th>員工ID</th>
			<th>優惠券名稱</th>
			<th>折扣數值</th>
			<th>優惠券狀態</th>
			<th>啟用門檻</th>
			<th>開始時間</th>
			<th>結束時間</th>
		</tr>
		<tr>
			<td><%=couponVO.getCouponid()%></td>
			<td><%=couponVO.getEmployeeid()%></td>
			<td><%=couponVO.getCouponname()%></td>
			<td><%=couponVO.getCouponvalue()%></td>
			<td><%=couponVO.getCouponstate()%></td>
			<td><%=couponVO.getCouponstandard()%></td>
			<td><%=couponVO.getCouponst()%></td>
			<td><%=couponVO.getCouponed()%></td>
		</tr>
	</table>

</body>
</html>