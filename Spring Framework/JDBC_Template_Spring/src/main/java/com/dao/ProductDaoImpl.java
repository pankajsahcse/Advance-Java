package com.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.model.Product;

@Repository
public class ProductDaoImpl implements ProductDao {

	@Autowired
	private JdbcTemplate jdbctemp;

	@Override
	public boolean addProduct(Product p) {
		String sql = "INSERT INTO PRODUCT VALUES(?,?,?,?,?)";

		int n = jdbctemp.update(sql,
				new Object[] { p.getMfgdate(), p.getPid(), p.getPrice(), p.getQty(), p.getPname() });

		return n > 0;
	}

	@Override
	public boolean deleteById(int pid) {
		String sql = "DELETE FROM product WHERE pid = ?";
		int rowsAffected = jdbctemp.update(sql, pid);
		return rowsAffected > 0;
	}

	@Override
	public boolean updateById(int pid, int qty, double price) {
		String sql = "UPDATE product SET qty = ?, price = ? WHERE pid = ?";

		int rowsAffected = jdbctemp.update(sql, new Object[] { qty, price, pid });
		return rowsAffected > 0;
	}

	@Override
	public List<Product> getAllProducts() {
		String sql = "SELECT pid, qty,pname,mfgdate, price FROM product";

		return jdbctemp.query(sql, (rs, rowNum) -> {
			Product p = new Product();
			p.setPid(rs.getInt("pid"));
			p.setQty(rs.getInt("qty"));
			p.setPname(rs.getString("pname"));
			p.setMfgdate(rs.getDate("mfgdate").toLocalDate());
			p.setPrice(rs.getDouble("price"));

			return p;
		});
	}

	@Override
	public Product getProductById(int pid) {

		String sql = "SELECT * FROM PRODUCT WHERE PID = ?";

		Product product = jdbctemp.queryForObject(sql, (rs, rownumber) -> {
			Product p = new Product();
			
			p.setPid(rs.getInt("pid"));
			p.setQty(rs.getInt("qty"));
			p.setPname(rs.getString("pname"));
			p.setMfgdate(rs.getDate("mfgdate").toLocalDate());
			p.setPrice(rs.getDouble("price"));

			return p;

		}, pid);

		return product;
	}

	@Override
	public List<Product> getSortedProduct() {
		String sql = "SELECT * FROM PRODUCT ORDER BY PRICE DESC";
		
		return jdbctemp.query(sql, (rs, rowNum) -> {
			Product p = new Product();
			p.setPid(rs.getInt("pid"));
			p.setQty(rs.getInt("qty"));
			p.setPname(rs.getString("pname"));
			p.setMfgdate(rs.getDate("mfgdate").toLocalDate());
			p.setPrice(rs.getDouble("price"));

			return p;
		});
	}

}
