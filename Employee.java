package com.codegnan.collections;

import java.util.Objects;

public class Employee {
	private int id;
	private String ename;
	private double esalary;
	private String eaddres;
	public Employee(int id, String ename, double esalary, String eaddres) {
		super();
		this.id = id;
		this.ename = ename;
		this.esalary = esalary;
		this.eaddres = eaddres;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public double getEsalary() {
		return esalary;
	}
	public void setEsalary(double esalary) {
		this.esalary = esalary;
	}
	public String getEaddres() {
		return eaddres;
	}
	public void setEaddres(String eaddres) {
		this.eaddres = eaddres;
	}
	@Override
	public int hashCode() {
		return Objects.hash(eaddres, ename, esalary, id);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return Objects.equals(eaddres, other.eaddres) && Objects.equals(ename, other.ename)
				&& Double.doubleToLongBits(esalary) == Double.doubleToLongBits(other.esalary) && id == other.id;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", ename=" + ename + ", esalary=" + esalary + ", eaddres=" + eaddres + "]";
	}
	
}
