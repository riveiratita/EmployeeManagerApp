package main;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Observable;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {

	// connection
	private final String URL = "jdbc:mysql://localhost:3308/EmployeeDB";
	private final String USERNAME = "root";
	private final String PASSWORD = "";

	Scene scene;
	Label nameLabel, positionLabel, emailLabel, departmentLabel;
	TextField nameField, positionField, emailField;
	Button addButton, updateButton, deleteButton;
	ComboBox<String> departmentComboBox = new ComboBox<>();
	HBox buttonBox = new HBox(10);
	VBox mainVBox = new VBox(10);

	TableView<Employee> employeeTableView;
	ObservableList<Employee> employeeList; // ga ngerti

	@Override
	public void start(Stage primaryStage) throws Exception {
		// TODO Auto-generated method stub

		nameLabel = new Label("Nama");
		positionLabel = new Label("Position");
		departmentLabel = new Label("Department");
		emailLabel = new Label("Email");
		nameField = new TextField();
		positionField = new TextField();
		emailField = new TextField();

		departmentComboBox.getItems().addAll("HR", "IT", "Marketing", "Finance");

		// create table view //ga ngerti
		employeeTableView = new TableView<>();
		employeeTableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY); // ga ngerti

		TableColumn<Employee, Integer> idColumn = new TableColumn<>("ID");
		idColumn.setCellValueFactory(data -> data.getValue().getEmployeeId().asObject()); // ga ngerti

		TableColumn<Employee, String> nameColumn = new TableColumn<>("Name");
		nameColumn.setCellValueFactory(data -> data.getValue().getEmployeeName()); // ga ngerti

		TableColumn<Employee, String> positionColumn = new TableColumn<>("Position");
		positionColumn.setCellValueFactory(data -> data.getValue().getEmployeePosition()); // ga ngerti

		TableColumn<Employee, String> departmentColumn = new TableColumn<>("Department");
		departmentColumn.setCellValueFactory(data -> data.getValue().getEmployeeDepartment()); // ga ngerti

		TableColumn<Employee, String> emailColumn = new TableColumn<>("Email");
		emailColumn.setCellValueFactory(data -> data.getValue().getEmployeeEmail()); // ga ngerti

		employeeTableView.getColumns().addAll(idColumn, nameColumn, departmentColumn, positionColumn, emailColumn);
		employeeTableView.setItems(employeeList);

		addButton = new Button("Add");
		addButton.setOnAction(e -> add());
		updateButton = new Button("Update");
		deleteButton = new Button("Delete");
		deleteButton.setOnAction(e -> delete());

		// layout
		GridPane gridPane = new GridPane();
		gridPane.setHgap(10);
		gridPane.setVgap(10);

		gridPane.add(nameLabel, 0, 0);
		gridPane.add(positionLabel, 0, 1);
		gridPane.add(departmentLabel, 0, 2);
		gridPane.add(emailLabel, 0, 3);
		gridPane.add(nameField, 1, 0);
		gridPane.add(positionField, 1, 1);
		gridPane.add(departmentComboBox, 1, 2);
		gridPane.add(emailField, 1, 3);
		gridPane.add(buttonBox, 1, 4);

		buttonBox.getChildren().addAll(addButton, updateButton, deleteButton);

		mainVBox.setPadding(new Insets(15));
		mainVBox.getChildren().addAll(gridPane, buttonBox, employeeTableView);

		scene = new Scene(mainVBox, 400, 600);
		primaryStage.setScene(scene);
		primaryStage.show();
		load();

	}

	// load data dari database -> ngambil data dari database dan dimasukkan ke
	// employeeList
	private void load() {
		employeeList = FXCollections.observableArrayList();

		try {
			Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD); // buat access ke database nya
			String query = "SELECT * FROM Employee"; // buat ngambil semua data dari table employee
			PreparedStatement ps = conn.prepareStatement(query);
			ResultSet rs = ps.executeQuery(); // buat ngejalanin querynya

			while (rs.next()) { // narik datanya terus secara berulang, kalo datanya abis bakal stop
				// cara 1
				Integer employeeId = rs.getInt("employeeId");
				String employeeName = rs.getString("employeeName");
				String employeePosition = rs.getString("employeePosition");
				String employeeDepartment = rs.getString("employeeDepartment");
				String employeeEmail = rs.getString("employeeEmail");
				
				// cara 2
//				Integer id = rs.getInt(1);
//				String name = rs.getString(2);
//				String position = rs.getString(3);
//				String departement = rs.getString(4);
//				String emial = rs.getString(5);

				employeeList.add(
						new Employee(employeeId, employeeName, employeePosition, employeeDepartment, employeeEmail));

			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();

		}

		employeeTableView.setItems(employeeList);

	}

	private void add() { //kalo pencet tombol add bakal ngejalanin
		String name = nameField.getText();
		String position = positionField.getText();
		String department = departmentComboBox.getValue();
		String email = emailField.getText();

		if (name.isEmpty() || position.isEmpty() || department.isBlank() || email.isEmpty()) {
			Alert alert = new Alert(Alert.AlertType.WARNING, "Fill empty field", ButtonType.OK);
			alert.show();
			return;
		}

		try {
			Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			String query = "INSERT INTO Employee(EmployeeName, EmployeePosition, EmployeeDepartment, EmployeeEmail)"
					+ " VALUES (?,?,?,?)";
			PreparedStatement ps = conn.prepareStatement(query);
			ps.setString(1, name);
			ps.setString(2, position);
			ps.setString(3, department);
			ps.setString(4, email);
			ps.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		nameField.clear();
		positionField.clear();
		departmentComboBox.setValue(null);
		emailField.clear();

		load();
	}

	private void delete() {
		Employee selectedEmployee = employeeTableView.getSelectionModel().getSelectedItem();
		
		if (selectedEmployee == null) {
			Alert alert = new Alert(Alert.AlertType.WARNING, "Select data you want to delete", ButtonType.CLOSE);
			alert.show();
			return;
		}
		
		
		try {
			Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			String query = "DELETE FROM `Employee` WHERE EmployeeId = ?";
			PreparedStatement ps = conn.prepareStatement(query);
			ps.setInt(1, selectedEmployee.getEmployeeId().getValue());
			ps.executeUpdate();
			
			employeeList.remove(selectedEmployee);
			employeeTableView.refresh();
		
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
