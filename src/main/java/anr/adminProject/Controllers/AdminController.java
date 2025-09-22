package anr.adminProject.Controllers;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import anr.adminProject.Entity.ColumnSchema;
import anr.adminProject.Entity.EmployeeDetails;
import anr.adminProject.Services.AdminService;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/admin")
public class AdminController {

	@Autowired
	private AdminService adminService;

	// api to add a column in table

	@PostMapping("/addCol")
	public ResponseEntity<?> createCol(@RequestBody ColumnSchema columnSchema) {
		if (!adminService.createColumn(columnSchema))
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Cannot create column");

		return ResponseEntity.ok().body("Column created succesfully");
	}

	// api to get all columns

	@GetMapping("/getAllCol")
	public ResponseEntity<?> getAllCol() {
		List<ColumnSchema> columns = adminService.getAllColumns();
		if (columns == null)
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No colums founded");

		return ResponseEntity.ok().body(columns);
	}

	// api to create a employee

	@PostMapping("/createEmployee")
	public ResponseEntity<?> postMethodName(@RequestBody EmployeeDetails employeeDetails) {
		if (!adminService.addEmployee(employeeDetails)) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Employee not created...");
		}

		return ResponseEntity.ok().body("Employee created successfully...");

	}

	// api to update a employee

	@PutMapping("/updateEmployee/{id}")
	public ResponseEntity<?> updateEmp(@PathVariable("id") Integer id, @RequestBody EmployeeDetails employeeDetails) {
		if (!adminService.updateEmployee(id, employeeDetails))
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Cannot update employee");

		return ResponseEntity.ok().body("Employee updated successfully");
	}

	// api to delete a employee

	@DeleteMapping("/deleteEmployee/{id}")
	public ResponseEntity<?> deleteEmployee(@PathVariable("id") Integer id) {

		if (!adminService.deleteEmp(id))
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Employee not deleted...");

		return ResponseEntity.ok().body("Employee deleted successfully....");
	}

	// api to get all Employees data

	@GetMapping("/getAllEmployees")
	public ResponseEntity<List<EmployeeDetails>> getDetails() {
		List<EmployeeDetails> employeeDetails = adminService.getDetails2();

		if (employeeDetails == null) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}

		return ResponseEntity.ok().body(employeeDetails);
	}

}
