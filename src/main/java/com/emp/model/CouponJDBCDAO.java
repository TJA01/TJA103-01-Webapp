package com.emp.model;

import java.util.*;
import java.sql.*;

public class CouponJDBCDAO implements CouponDAO_interface {
	String driver = "com.mysql.cj.jdbc.Driver";
	String url = "jdbc:mysql://localhost:3306/db01?serverTimezone=Asia/Taipei";
	String userid = "root";
	String passwd = "123456";
	
	private static final String INSERT_STMT = 
			"INSERT INTO coupon (EmployeeID,CouponName,CouponType,CouponValue,CouponState,CouponStandard,CouponST,CouponED) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
		private static final String GET_ALL_STMT = 
			"SELECT CouponID,EmployeeID,CouponName,CouponType,CouponValue,CouponState,CouponStandard,CouponST,CouponED FROM Coupon order by couponid";
		private static final String GET_ONE_STMT = 
			"SELECT CouponID,EmployeeID,CouponName,CouponType,CouponValue,CouponState,CouponStandard,CouponST,CouponED FROM Coupon where CouponID = ?";
		private static final String UPDATE = 
			"UPDATE coupon set EmployeeID=?, CouponName=?, CouponType=?, CouponValue=?, CouponState=?, CouponStandard=?, CouponST = ?, CouponED = ? where CouponID = ?";
		
		@Override
		public void insert(CouponVO couponVO) {

			Connection con = null;
			PreparedStatement pstmt = null;

			try {

				Class.forName(driver);
				con = DriverManager.getConnection(url, userid, passwd);
				pstmt = con.prepareStatement(INSERT_STMT);

				pstmt.setInt(1, couponVO.getEmployeeid());
				pstmt.setString(2, couponVO.getCouponname());
				pstmt.setString(3, couponVO.getCoupontype());
				pstmt.setDouble(4, couponVO.getCouponvalue());
				pstmt.setInt(5, couponVO.getCouponstate());
				pstmt.setInt(6, couponVO.getCouponstandard());
				pstmt.setDate(7, couponVO.getCouponst());
				pstmt.setDate(8, couponVO.getCouponed());

				pstmt.executeUpdate();

				// Handle any driver errors
			} catch (ClassNotFoundException e) {
				throw new RuntimeException("Couldn't load database driver. "
						+ e.getMessage());
				// Handle any SQL errors
			} catch (SQLException se) {
				throw new RuntimeException("A database error occured. "
						+ se.getMessage());
				// Clean up JDBC resources
			} finally {
				if (pstmt != null) {
					try {
						pstmt.close();
					} catch (SQLException se) {
						se.printStackTrace(System.err);
					}
				}
				if (con != null) {
					try {
						con.close();
					} catch (Exception e) {
						e.printStackTrace(System.err);
					}
				}
			}

		}
		
		@Override
		public void update(CouponVO couponVO) {

			Connection con = null;
			PreparedStatement pstmt = null;

			try {

				Class.forName(driver);
				con = DriverManager.getConnection(url, userid, passwd);
				pstmt = con.prepareStatement(UPDATE);

				pstmt.setInt(1, couponVO.getEmployeeid());
				pstmt.setString(2, couponVO.getCouponname());
				pstmt.setString(3, couponVO.getCoupontype());
				pstmt.setDouble(4, couponVO.getCouponvalue());
				pstmt.setInt(5, couponVO.getCouponstate());
				pstmt.setInt(6, couponVO.getCouponstandard());
				pstmt.setDate(7, couponVO.getCouponst());
				pstmt.setDate(8, couponVO.getCouponed());
				pstmt.setInt(9, couponVO.getCouponid());

				pstmt.executeUpdate();

				// Handle any driver errors
			} catch (ClassNotFoundException e) {
				throw new RuntimeException("Couldn't load database driver. "
						+ e.getMessage());
				// Handle any SQL errors
			} catch (SQLException se) {
				throw new RuntimeException("A database error occured. "
						+ se.getMessage());
				// Clean up JDBC resources
			} finally {
				if (pstmt != null) {
					try {
						pstmt.close();
					} catch (SQLException se) {
						se.printStackTrace(System.err);
					}
				}
				if (con != null) {
					try {
						con.close();
					} catch (Exception e) {
						e.printStackTrace(System.err);
					}
				}
			}

		}
		
		@Override
		public CouponVO findByPrimaryKey(Integer couponid) {

			CouponVO couponVO = null;
			Connection con = null;
			PreparedStatement pstmt = null;
			ResultSet rs = null;

			try {

				Class.forName(driver);
				con = DriverManager.getConnection(url, userid, passwd);
				pstmt = con.prepareStatement(GET_ONE_STMT);

				pstmt.setInt(1, couponid);

				rs = pstmt.executeQuery();

				while (rs.next()) {
					// empVo 也稱為 Domain objects
					couponVO = new CouponVO();
					couponVO.setCouponid(rs.getInt("CouponID"));
					couponVO.setEmployeeid(rs.getInt("EmployeeID"));
					couponVO.setCouponname(rs.getString("CouponName"));
					couponVO.setCoupontype(rs.getString("CouponType"));
					couponVO.setCouponvalue(rs.getDouble("CouponValue"));
					couponVO.setCouponstate(rs.getInt("CouponState"));
					couponVO.setCouponstandard(rs.getInt("CouponStandard"));
					couponVO.setCouponst(rs.getDate("CouponST"));
					couponVO.setCouponed(rs.getDate("CouponED"));
				}

				// Handle any driver errors
			} catch (ClassNotFoundException e) {
				throw new RuntimeException("Couldn't load database driver. "
						+ e.getMessage());
				// Handle any SQL errors
			} catch (SQLException se) {
				throw new RuntimeException("A database error occured. "
						+ se.getMessage());
				// Clean up JDBC resources
			} finally {
				if (rs != null) {
					try {
						rs.close();
					} catch (SQLException se) {
						se.printStackTrace(System.err);
					}
				}
				if (pstmt != null) {
					try {
						pstmt.close();
					} catch (SQLException se) {
						se.printStackTrace(System.err);
					}
				}
				if (con != null) {
					try {
						con.close();
					} catch (Exception e) {
						e.printStackTrace(System.err);
					}
				}
			}
			return couponVO;
		}
		
		@Override
		public List<CouponVO> getAll() {
			List<CouponVO> list = new ArrayList<CouponVO>();
			CouponVO couponVO = null;

			Connection con = null;
			PreparedStatement pstmt = null;
			ResultSet rs = null;

			try {

				Class.forName(driver);
				con = DriverManager.getConnection(url, userid, passwd);
				pstmt = con.prepareStatement(GET_ALL_STMT);
				rs = pstmt.executeQuery();

				while (rs.next()) {
					// empVO 也稱為 Domain objects
					couponVO = new CouponVO();
					couponVO.setCouponid(rs.getInt("CouponID"));
					couponVO.setEmployeeid(rs.getInt("EmployeeID"));
					couponVO.setCouponname(rs.getString("CouponName"));
					couponVO.setCoupontype(rs.getString("CouponType"));
					couponVO.setCouponvalue(rs.getDouble("CouponValue"));
					couponVO.setCouponstate(rs.getInt("CouponState"));
					couponVO.setCouponstandard(rs.getInt("CouponStandard"));
					couponVO.setCouponst(rs.getDate("CouponST"));
					couponVO.setCouponed(rs.getDate("CouponED"));
					list.add(couponVO); // Store the row in the list
				}

				// Handle any driver errors
			} catch (ClassNotFoundException e) {
				throw new RuntimeException("Couldn't load database driver. "
						+ e.getMessage());
				// Handle any SQL errors
			} catch (SQLException se) {
				throw new RuntimeException("A database error occured. "
						+ se.getMessage());
				// Clean up JDBC resources
			} finally {
				if (rs != null) {
					try {
						rs.close();
					} catch (SQLException se) {
						se.printStackTrace(System.err);
					}
				}
				if (pstmt != null) {
					try {
						pstmt.close();
					} catch (SQLException se) {
						se.printStackTrace(System.err);
					}
				}
				if (con != null) {
					try {
						con.close();
					} catch (Exception e) {
						e.printStackTrace(System.err);
					}
				}
			}
			return list;
		}
		
		public static void main(String[] args) {

			CouponJDBCDAO dao = new CouponJDBCDAO();

			List<CouponVO> list = dao.getAll();
			for (CouponVO aEmp : list) {
				System.out.print(aEmp.getCouponid() + ",");
				System.out.print(aEmp.getEmployeeid() + ",");
				System.out.print(aEmp.getCouponname() + ",");
				System.out.print(aEmp.getCoupontype() + ",");
				System.out.print(aEmp.getCouponvalue() + ",");
				System.out.print(aEmp.getCouponstate() + ",");
				System.out.print(aEmp.getCouponstandard() + ",");
				System.out.print(aEmp.getCouponst() + ",");
				System.out.print(aEmp.getCouponed() + ",");
				System.out.println();
			}
		}
}