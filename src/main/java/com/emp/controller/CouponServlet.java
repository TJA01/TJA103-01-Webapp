package com.emp.controller;

import java.io.*;
import java.util.*;

import jakarta.servlet.*;
import jakarta.servlet.http.*;

import com.emp.model.*;

public class CouponServlet extends HttpServlet {
	
	public void doGet(HttpServletRequest req, HttpServletResponse res)
			throws ServletException, IOException {
		doPost(req, res);
	}

	public void doPost(HttpServletRequest req, HttpServletResponse res)
			throws ServletException, IOException {

		req.setCharacterEncoding("UTF-8");
		String action = req.getParameter("action");
		
		
		if ("getOne_For_Display".equals(action)) { // 來自select_page.jsp的請求

			List<String> errorMsgs = new LinkedList<String>();
			// Store this set in the request scope, in case we need to
			// send the ErrorPage view.
			req.setAttribute("errorMsgs", errorMsgs);

				/***************************1.接收請求參數 - 輸入格式的錯誤處理**********************/
				String str = req.getParameter("coupon");
				if (str == null || (str.trim()).length() == 0) {
					errorMsgs.add("請輸入優惠券編號");
				}
				// Send the use back to the form, if there were errors
				if (!errorMsgs.isEmpty()) {
					RequestDispatcher failureView = req
							.getRequestDispatcher("/back_end/emp/select_page.jsp");
					failureView.forward(req, res);
					return;//程式中斷
				}
				
				Integer coupon = null;
				try {
					coupon = Integer.valueOf(str);
				} catch (Exception e) {
					errorMsgs.add("優惠券編號格式不正確");
				}
				// Send the use back to the form, if there were errors
				if (!errorMsgs.isEmpty()) {
					RequestDispatcher failureView = req
							.getRequestDispatcher("/back_end/emp/select_page.jsp");
					failureView.forward(req, res);
					return;//程式中斷
				}
				
				/***************************2.開始查詢資料*****************************************/
				CouponService couponSvc = new CouponService();
				CouponVO couponVO = couponSvc.getOneCoupon(coupon);
				if (couponVO == null) {
					errorMsgs.add("查無資料");
				}
				// Send the use back to the form, if there were errors
				if (!errorMsgs.isEmpty()) {
					RequestDispatcher failureView = req
							.getRequestDispatcher("/back_end/emp/select_page.jsp");
					failureView.forward(req, res);
					return;//程式中斷
				}
				
				/***************************3.查詢完成,準備轉交(Send the Success view)*************/
				req.setAttribute("couponVO", couponVO); // 資料庫取出的empVO物件,存入req
				String url = "/back_end/emp/listOneEmp.jsp";
				RequestDispatcher successView = req.getRequestDispatcher(url); // 成功轉交 listOneEmp.jsp
				successView.forward(req, res);
		}
		
		
		if ("getOne_For_Update".equals(action)) { // 來自listAllEmp.jsp的請求

			List<String> errorMsgs = new LinkedList<String>();
			// Store this set in the request scope, in case we need to
			// send the ErrorPage view.
			req.setAttribute("errorMsgs", errorMsgs);
			
				/***************************1.接收請求參數****************************************/
				Integer couponid = Integer.valueOf(req.getParameter("coupon"));
				
				/***************************2.開始查詢資料****************************************/
				CouponService couponSvc = new CouponService();
				CouponVO couponVO = couponSvc.getOneCoupon(couponid);
								
				/***************************3.查詢完成,準備轉交(Send the Success view)************/
				req.setAttribute("couponVO", couponVO);         // 資料庫取出的empVO物件,存入req
				String url = "/back_end/emp/update_emp_input.jsp";
				RequestDispatcher successView = req.getRequestDispatcher(url);// 成功轉交 update_emp_input.jsp
				successView.forward(req, res);
		}
		
		
		if ("update".equals(action)) { // 來自update_emp_input.jsp的請求
			
			List<String> errorMsgs = new LinkedList<String>();
			// Store this set in the request scope, in case we need to
			// send the ErrorPage view.
			req.setAttribute("errorMsgs", errorMsgs);
		
				/***************************1.接收請求參數 - 輸入格式的錯誤處理**********************/

Integer couponid = Integer.valueOf(req.getParameter("coupon").trim());

Integer employeeid = Integer.valueOf(req.getParameter("employeeid").trim());
				
String couponname = req.getParameter("couponname");
				String couponNameReg = "^[(\u4e00-\u9fa5)(a-zA-Z0-9)]{2,10}$";
				if (couponname == null || couponname.trim().length() == 0) {
					errorMsgs.add("優惠券名稱: 請勿空白");
				} else if(!couponname.trim().matches(couponNameReg)) { 
					errorMsgs.add("優惠券名稱: 只能是中、英文字母、數字 , 且長度只能在2到10之間");
	            }
				
String coupontype = req.getParameter("coupontype").trim();
				String couponTypeReg = "^[\u4e00-\u9fa5]{2,10}$";				
				if (coupontype == null || coupontype.trim().length() == 0) {
					errorMsgs.add("折扣類型: 請勿空白");
				} else if(!coupontype.trim().matches(couponTypeReg)) { 
					errorMsgs.add("折扣類型: 只能是中文, 且長度只能在2到10之間");
				}
				
				Double couponvalue = null;
				try {
					couponvalue = Double.valueOf(req.getParameter("couponvalue").trim());
			} catch (NumberFormatException e) {
				couponvalue = 0.0;
				errorMsgs.add("折扣數值請填數字.");
			}
				
Integer couponstate = Integer.valueOf(req.getParameter("couponstate").trim());
				
Integer couponstandard = Integer.valueOf(req.getParameter("couponstandard").trim());
				
				java.sql.Date couponst = null;
				try {
couponst = java.sql.Date.valueOf(req.getParameter("couponst").trim());
				} catch (IllegalArgumentException e) {
					couponst=new java.sql.Date(System.currentTimeMillis());
					errorMsgs.add("請輸入開始日期!");
				}
				
				java.sql.Date couponed = null;
				try {
couponed = java.sql.Date.valueOf(req.getParameter("couponed").trim());
				} catch (IllegalArgumentException e) {
					couponed=new java.sql.Date(System.currentTimeMillis());
					errorMsgs.add("請輸入結束日期!");
				}


				CouponVO couponVO = new CouponVO();
				couponVO.setEmployeeid(employeeid);
				couponVO.setCouponname(couponname);
				couponVO.setCoupontype(coupontype);
				couponVO.setCouponvalue(couponvalue);
				couponVO.setCouponstandard(couponstandard);
				couponVO.setCouponstate(couponstate);
				couponVO.setCouponst(couponst);
				couponVO.setCouponed(couponed);

//				 Send the use back to the form, if there were errors
				if (!errorMsgs.isEmpty()) {
req.setAttribute("couponVO", couponVO); // 含有輸入格式錯誤的empVO物件,也存入req
					RequestDispatcher failureView = req
							.getRequestDispatcher("/back_end/emp/update_emp_input.jsp");
					failureView.forward(req, res);
					return; //程式中斷
				}
				
				/***************************2.開始修改資料*****************************************/
				CouponService couponSvc = new CouponService();
				couponVO = couponSvc.updateCoupon(couponid, employeeid, couponname, coupontype, couponvalue, couponstate,couponstandard, couponst, couponed);
				
				/***************************3.修改完成,準備轉交(Send the Success view)*************/
				req.setAttribute("couponVO", couponVO); // 資料庫update成功後,正確的的empVO物件,存入req
				String url = "/back_end/emp/listOneEmp.jsp";
				RequestDispatcher successView = req.getRequestDispatcher(url); // 修改成功後,轉交listOneEmp.jsp
				successView.forward(req, res);
		}
		
if ("insert".equals(action)) { // 來自update_emp_input.jsp的請求
			
			List<String> errorMsgs = new LinkedList<String>();
			// Store this set in the request scope, in case we need to
			// send the ErrorPage view.
			req.setAttribute("errorMsgs", errorMsgs);
		
				/***************************1.接收請求參數 - 輸入格式的錯誤處理**********************/

Integer employeeid = Integer.valueOf(req.getParameter("employeeid"));
				
String couponname = req.getParameter("couponname").trim();
				String couponNameReg = "^[(\u4e00-\u9fa5)(a-zA-Z0-9)]{2,10}$";
				if (couponname == null || couponname.trim().length() == 0) {
					errorMsgs.add("優惠券名稱: 請勿空白");
				} else if(!couponname.trim().matches(couponNameReg)) { 
					errorMsgs.add("優惠券名稱: 只能是中、英文字母、數字 , 且長度只能在2到10之間");
	            }
				
String coupontype = req.getParameter("coupontype").trim();
				String couponTypeReg = "^[\u4e00-\u9fa5]{2,10}$";				
				if (coupontype == null || coupontype.trim().length() == 0) {
					errorMsgs.add("折扣類型: 請勿空白");
				} else if(!coupontype.trim().matches(couponTypeReg)) { 
					errorMsgs.add("折扣類型: 只能是中文, 且長度只能在2到10之間");
				}
				
				Double couponvalue = null;
				try {
couponvalue = Double.valueOf(req.getParameter("couponvalue").trim());
			} catch (NumberFormatException e) {
				couponvalue = 0.0;
				errorMsgs.add("折扣數值請填數字.");
			}
				
Integer couponstate = Integer.valueOf(req.getParameter("couponstate").trim());
				
Integer couponstandard = Integer.valueOf(req.getParameter("couponstandard").trim());
				
				java.sql.Date couponst = null;
				try {
couponst = java.sql.Date.valueOf(req.getParameter("couponst").trim());
				} catch (IllegalArgumentException e) {
					couponst=new java.sql.Date(System.currentTimeMillis());
					errorMsgs.add("請輸入開始日期!");
				}
				
				java.sql.Date couponed = null;
				try {
couponed = java.sql.Date.valueOf(req.getParameter("couponed").trim());
				} catch (IllegalArgumentException e) {
					couponed=new java.sql.Date(System.currentTimeMillis());
					errorMsgs.add("請輸入結束日期!");
				}


				CouponVO couponVO = new CouponVO();
				couponVO.setEmployeeid(employeeid);
				couponVO.setCouponname(couponname);
				couponVO.setCoupontype(coupontype);
				couponVO.setCouponvalue(couponvalue);
				couponVO.setCouponstandard(couponstandard);
				couponVO.setCouponstate(couponstate);
				couponVO.setCouponst(couponst);
				couponVO.setCouponed(couponed);

//				 Send the use back to the form, if there were errors
				if (!errorMsgs.isEmpty()) {
req.setAttribute("couponVO", couponVO); // 含有輸入格式錯誤的empVO物件,也存入req
					RequestDispatcher failureView = req
							.getRequestDispatcher("/back_end/emp/update_emp_input.jsp");
					failureView.forward(req, res);
					return; //程式中斷
				}
				
				/***************************2.開始修改資料*****************************************/
				CouponService couponSvc = new CouponService();
				couponVO = couponSvc.addCoupon( employeeid, couponname, coupontype, couponvalue, couponstate,couponstandard, couponst, couponed);
				
				/***************************3.修改完成,準備轉交(Send the Success view)*************/
				req.setAttribute("couponVO", couponVO); // 資料庫update成功後,正確的的empVO物件,存入req
				String url = "/back_end/emp/listOneEmp.jsp";
				RequestDispatcher successView = req.getRequestDispatcher(url); // 修改成功後,轉交listOneEmp.jsp
				successView.forward(req, res);
		}
	}
	
}
