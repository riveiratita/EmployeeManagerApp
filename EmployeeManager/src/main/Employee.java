package main;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class Employee {
	private SimpleIntegerProperty employeeId;
	private SimpleStringProperty employeeName;
	private SimpleStringProperty employeePosition;
	private SimpleStringProperty employeeDepartment;
	private SimpleStringProperty employeeEmail;

	public Employee(Integer employeeId, String employeeName, String employeePosition, String employeeDepartment,
			String employeeEmail) {
		super();
		this.employeeId = new SimpleIntegerProperty(employeeId);
		this.employeeName = new SimpleStringProperty(employeeName);
		this.employeePosition = new SimpleStringProperty(employeePosition);
		this.employeeDepartment =  new SimpleStringProperty(employeeDepartment);
		this.employeeEmail = new SimpleStringProperty(employeeEmail);
	}

	public SimpleIntegerProperty getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(SimpleIntegerProperty employeeId) {
		this.employeeId = employeeId;
	}

	public SimpleStringProperty getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(SimpleStringProperty employeeName) {
		this.employeeName = employeeName;
	}

	public SimpleStringProperty getEmployeePosition() {
		return employeePosition;
	}

	public void setEmployeePosition(SimpleStringProperty employeePosition) {
		this.employeePosition = employeePosition;
	}

	public SimpleStringProperty getEmployeeDepartment() {
		return employeeDepartment;
	}

	public void setEmployeeDepartment(SimpleStringProperty employeeDepartment) {
		this.employeeDepartment = employeeDepartment;
	}

	public SimpleStringProperty getEmployeeEmail() {
		return employeeEmail;
	}

	public void setEmployeeEmail(SimpleStringProperty employeeEmail) {
		this.employeeEmail = employeeEmail;
	}

}
