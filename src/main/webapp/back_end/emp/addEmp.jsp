<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="com.emp.model.*"%>

<% //見com.emp.controller.EmpServlet.java第238行存入req的empVO物件 (此為輸入格式有錯誤時的empVO物件)
   CouponVO couponVO = (CouponVO) request.getAttribute("couponVO");
%>
--<%= couponVO==null %>--${couponVO.couponid}-- <!-- line 100 -->
<html>
<head>
<meta http-equiv="X-UA-Compatible" content="IE=edge,chrome=1"/>
<title>優惠券新增 - addEmp.jsp</title>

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
	width: 450px;
	background-color: white;
	margin-top: 1px;
	margin-bottom: 1px;
  }
  table, th, td {
    border: 0px solid #CCCCFF;
  }
  th, td {
    padding: 1px;
  }
</style>

</head>
<body bgcolor='white'>

<table id="table-1">
	<tr><td>
		 <h3>優惠券新增 - addEmp.jsp</h3></td><td>
		 <h4><a href="select_page.jsp"><img src="<%=request.getContextPath()%>/resources/images/tomcat.png" width="100" height="100" border="0">回首頁</a></h4>
	</td></tr>
</table>

<h3>資料新增:</h3>

<%-- 錯誤表列 --%>
<c:if test="${not empty errorMsgs}">
	<font style="color:red">請修正以下錯誤:</font>
	<ul>
		<c:forEach var="message" items="${errorMsgs}">
			<li style="color:red">${message}</li>
		</c:forEach>
	</ul>
</c:if>

<FORM METHOD="post" ACTION="<%=request.getContextPath()%>/coupon/coupon.do" name="form1">
<table>
	
	
	
	
	<tr>
		<td>員工編號:</td>
		<td><input type="TEXT" name="employeeid" value="<%= (couponVO==null)? "1006" : couponVO.getEmployeeid()%>" size="45"/></td>
	</tr>
	<tr>
		<td>優惠券名稱:</td>
		<td><input type="TEXT" name="couponname"   value="<%= (couponVO==null)? "六周年" : couponVO.getCouponname()%>" size="45"/></td>
	</tr>
	<tr>
		<td>折扣類型:</td>
		<td><input type="TEXT" name="coupontype"   value="<%= (couponVO==null)? "百分比" : couponVO.getCoupontype()%>" size="45"/></td>
	</tr>
	<tr>
		<td>折扣數值:</td>
		<td><input type="TEXT" name="couponvalue"   value="<%= (couponVO==null)? "9" : couponVO.getCouponvalue()%>" size="45"/></td>
	</tr>
	<tr>
		<td>啟用狀態:</td>
		<td><input type="TEXT" name="couponstate"   value="<%= (couponVO==null)? "1" : couponVO.getCouponstate()%>" size="45"/></td>
	</tr>
	<tr>
		<td>啟用門檻:</td>
		<td><input type="TEXT" name="couponstandard"   value="<%= (couponVO==null)? "16000" : couponVO.getCouponstandard()%>" size="45"/></td>
	</tr>
	<tr>
		<td>開始時間:</td>
		<td><input name=couponst id="f_date1" type="text" ></td>
	</tr>
	<tr>
		<td>結束時間:</td>
		<td><input name="couponed" id="f_date2" type="text" ></td>
	</tr>
	

	<jsp:useBean id="deptSvc" scope="page" class="com.emp.model.CouponService" />

</table>
<br>
<input type="hidden" name="action" value="insert">
<input type="submit" value="送出新增"></FORM>

</body>



<!-- =========================================以下為 datetimepicker 之相關設定========================================== -->

<% 
  java.sql.Date couponst = null;
  try {
	  couponst = couponVO.getCouponst();
   } catch (Exception e) {
	   couponst = new java.sql.Date(System.currentTimeMillis());
   }
  java.sql.Date couponed = null;
  try {
	  couponed = couponVO.getCouponed();
   } catch (Exception e) {
	   couponst = new java.sql.Date(System.currentTimeMillis());
   }
%>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/datetimepicker/jquery.datetimepicker.css" />
<script src="<%=request.getContextPath()%>/datetimepicker/jquery.js"></script>
<script src="<%=request.getContextPath()%>/datetimepicker/jquery.datetimepicker.full.js"></script>

<style>
  .xdsoft_datetimepicker .xdsoft_datepicker {
           width:  300px;   /* width:  300px; */
  }
  .xdsoft_datetimepicker .xdsoft_timepicker .xdsoft_time_box {
           height: 151px;   /* height:  151px; */
  }
</style>

<script>
        $.datetimepicker.setLocale('zh');
        $('#f_date1').datetimepicker({
	       theme: '',              //theme: 'dark',
	       timepicker:false,       //timepicker:true,
	       step: 1,                //step: 60 (這是timepicker的預設間隔60分鐘)
	       format:'Y-m-d',         //format:'Y-m-d H:i:s',
		   value: '<%=couponst%>', // value:   new Date(),
           //disabledDates:        ['2017/06/08','2017/06/09','2017/06/10'], // 去除特定不含
           //startDate:	            '2017/07/10',  // 起始日
           //minDate:               '-1970-01-01', // 去除今日(不含)之前
           //maxDate:               '+1970-01-01'  // 去除今日(不含)之後
        });
        $.datetimepicker.setLocale('zh');
        $('#f_date2').datetimepicker({
 	       theme: '',              //theme: 'dark',
 	       timepicker:false,       //timepicker:true,
 	       step: 1,                //step: 60 (這是timepicker的預設間隔60分鐘)
 	       format:'Y-m-d',         //format:'Y-m-d H:i:s',
 		   value: '<%=couponed%>', // value:   new Date(),
            //disabledDates:        ['2017/06/08','2017/06/09','2017/06/10'], // 去除特定不含
            //startDate:	            '2017/07/10',  // 起始日
            //minDate:               '-1970-01-01', // 去除今日(不含)之前
            //maxDate:               '+1970-01-01'  // 去除今日(不含)之後
         });
        
        
        
</script>
</html>