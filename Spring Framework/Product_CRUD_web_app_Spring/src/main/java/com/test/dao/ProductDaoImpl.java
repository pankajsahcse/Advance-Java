package com.test.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.test.model.Product;

import jakarta.validation.Valid;

@Repository
public class ProductDaoImpl implements ProductDao {

	@Autowired
	private JdbcTemplate jdbctemplate;

	@Override
	public List<Product> getAllProduct() {

		String sql = "select * from myproductspring";

		List<Product> plist = jdbctemplate.query(sql, (rs, rownumber) -> {
			Product p = new Product();
			p.setPid(rs.getInt(1));
			p.setPname(rs.getString(2));
			p.setQty(rs.getInt(3));
			p.setPrice(rs.getDouble(4));
			p.setMfgdate(rs.getDate(5).toLocalDate());
			p.setImagefilename(rs.getString(6));
			return p;
		});
		return plist;
	}

	@Override
	public boolean deleteProduct(int pid) {

		String sql = "Delete from myproductspring where pid = ?";

		int n = jdbctemplate.update(sql, pid);

		return n > 0;
	}

	@Override
	public boolean addNewProduct(@Valid Product p) {

		String sql = "Insert into myproductspring values(?,?,?,?,?,?)";

		int n = jdbctemplate.update(sql, new Object[] { p.getPid(), p.getPname(), p.getQty(), p.getPrice(),
				p.getMfgdate(), p.getImagefilename() });

		return n > 0;
	}

	@Override
	public Product getProductById(int pid) {

		String sql = "select * from myproductspring where pid = ?";

		Product prod = jdbctemplate.queryForObject(sql, new Object[] { pid },
				new BeanPropertyRowMapper<>(Product.class));

		return prod;
	}

	@Override
	public boolean updateProduct(@Valid Product product) {

		String sql = "update myproductspring set qty=?,price=? where pid=?";

		int n = jdbctemplate.update(sql, new Object[] { product.getQty(), product.getPrice(), product.getPid() });
		return n > 0;
	}

}
