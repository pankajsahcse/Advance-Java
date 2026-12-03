package com.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "mystudent")
public class Student {

	@Id
	private int sid;
	@Column(length = 20)
	private String sname;
	
	@OneToOne(fetch = FetchType.LAZY)
   // @JoinColumn(name="addr_id") // our given name to join
	private Address addr;
	
	private double m1;
	private double m2;
	
	
	
	
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}




	public Student(int sid, String sname, Address addr, double m1, double m2) {
		super();
		this.sid = sid;
		this.sname = sname;
		this.addr = addr;
		this.m1 = m1;
		this.m2 = m2;
	}




	public int getSid() {
		return sid;
	}




	public void setSid(int sid) {
		this.sid = sid;
	}




	public String getSname() {
		return sname;
	}




	public void setSname(String sname) {
		this.sname = sname;
	}




	public Address getAddr() {
		return addr;
	}




	public void setAddr(Address addr) {
		this.addr = addr;
	}




	public double getM1() {
		return m1;
	}




	public void setM1(double m1) {
		this.m1 = m1;
	}




	public double getM2() {
		return m2;
	}




	public void setM2(double m2) {
		this.m2 = m2;
	}




	@Override
	public String toString() {
		return "Student [sid=" + sid + ", sname=" + sname + ", addr=" + addr + ", m1=" + m1 + ", m2=" + m2 + "]";
	}
	
	
}
