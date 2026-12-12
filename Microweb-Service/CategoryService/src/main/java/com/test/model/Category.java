package com.test.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "mycategory")
public class Category {

	@Id
	private int cid;
	private int pid;

	public Category() {
		super();
		
	}

	public Category(int cid, int pid) {
		super();
		this.cid = cid;
		this.pid = pid;
	}

	public int getCid() {
		return cid;
	}

	public void setCid(int cid) {
		this.cid = cid;
	}

	public int getPid() {
		return pid;
	}

	public void setPid(int pid) {
		this.pid = pid;
	}

	@Override
	public String toString() {
		return "Category [cid=" + cid + ", pid=" + pid + "]";
	}

}
