package com.emp.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

public class CouponDAO implements CouponDAO_interface {
	
	// 一個應用程式中,針對一個資料庫 ,共用一個DataSource即可
		private static DataSource ds = null;
		static {
			try {
				Context ctx = new InitialContext();
				ds = (DataSource) ctx.lookup("java:comp/env/jdbc/TestDB2");
			} catch (NamingException e) {
				e.printStackTrace();
			}
		}
		
		private static final String INSERT_STMT = 
				"INSERT INTO coupon (employeeid,couponname,coupontype,couponvalue,couponstate,couponstandard,couponst,couponed) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
			private static final String GET_ALL_STMT = 
				"SELECT couponid,employeeid,couponname,coupontype,couponvalue,couponstate,couponstandard,couponst,couponed FROM coupon order by couponid";
			private static final String GET_ONE_STMT = 
				"SELECT couponid,employeeid,couponname,coupontype,couponvalue,couponstate,couponstandard,couponst,couponed FROM coupon where couponid = ?";
			private static final String UPDATE = 
				"UPDATE coupon set employeeid=?, couponname=?, coupontype=?, couponvalue=?, couponstate=?, couponstandard=? , couponst = ?, couponed = ? where Couponid = ?";
			
			@Override
			public void insert(CouponVO couponVO) {

				Connection con = null;
				PreparedStatement pstmt = null;

				try {

					con = ds.getConnection();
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

					con = ds.getConnection();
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

					con = ds.getConnection();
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

					con = ds.getConnection();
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
}