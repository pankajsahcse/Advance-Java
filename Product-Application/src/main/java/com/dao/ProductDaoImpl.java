package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.db.DBConnect;
import com.model.Product;

public class ProductDaoImpl implements ProductDao {

	static Connection conn;

	static {
		conn = DBConnect.getConnection();
	}

	@Override
	public List<Product> fetchAllProduct() {

		List<Product> plist = new ArrayList<Product>();

		String query = "Select * from Product";

		try {
			PreparedStatement pst = conn.prepareStatement(query);
			ResultSet rs = pst.executeQuery();

			while (rs.next()) {

				Product p = new Product();

				p.setPid(rs.getInt("pid"));
				p.setPname(rs.getString("pname"));
				p.setQty(rs.getInt("qty"));
				p.setPrice(rs.getDouble("price"));

				// SQL Date to LocalDate
				p.setMfgdate(rs.getDate("mfgdate").toLocalDate());

				plist.add(p);

			}

		} catch (SQLException e) {

			e.printStackTrace();
		}

		return plist;
	}

	@Override
	public Product getProductById(int pid) {

		String query = "SELECT * FROM product WHERE pid = ?";

		try (PreparedStatement pst = conn.prepareStatement(query)) {

			pst.setInt(1, pid);

			try (ResultSet rs = pst.executeQuery()) {

				if (rs.next()) {

					LocalDate ld = rs.getDate("mfgdate").toLocalDate();

					return new Product(rs.getInt("pid"), rs.getString("pname"), rs.getInt("qty"), rs.getInt("price"),
							ld);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return null;
	}

	@Override
	public Boolean updateProduct(Product p) {

		try {

			String query = "Update product set qty = ?, price = ? , mfgdate = ? where pid = ?";
			PreparedStatement pst = conn.prepareStatement(query);
			pst.setInt(1, p.getQty());
			pst.setDouble(2, p.getPrice());

			pst.setDate(3, java.sql.Date.valueOf(p.getMfgdate()));

			pst.setInt(4, p.getPid());
			
			int i = pst.executeUpdate();

			return i > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}

	@Override
	public Boolean addProduct(Product p) {

		try {

			String q = "Insert into product (pname,qty,price,mfgdate) values(?,?,?,?)";
			PreparedStatement pst = conn.prepareStatement(q);

			pst.setString(1, p.getPname());
			pst.setInt(2, p.getQty());
			pst.setDouble(3, p.getPrice());
			pst.setDate(4, java.sql.Date.valueOf(p.getMfgdate()));

			int i = pst.executeUpdate();
			if (i > 0) {
				System.out.println("Product Insert Successfully");
				return true;
			} else {
				System.out.println("Something went wrong server");
				return false;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean deleteProductById(int pid) {

		try {

			String q = "Delete from product where pid = ?";
			PreparedStatement pst = conn.prepareStatement(q);

			pst.setInt(1, pid);

			int i = pst.executeUpdate();

			return i > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}

}
