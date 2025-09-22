package anr.adminProject.Services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import anr.adminProject.DAO.AdditionalDaoRepo;
import anr.adminProject.DAO.DaoRepo;
import anr.adminProject.Entity.ColumnSchema;
import anr.adminProject.Entity.EmployeeDetails;
import jakarta.transaction.Transactional;

@Service
public class AdminService {

  @Autowired
  private DaoRepo daoRepo;

  @Autowired
  private AdditionalDaoRepo additionalDaoRepo;

  // function to create a new column in table

  public boolean createColumn(ColumnSchema columnSchema) {

    ColumnSchema columnSchema2 = additionalDaoRepo.save(columnSchema);

    if (columnSchema2 == null)
      return false;

    return true;
  }

  // function to get all columns

  public List<ColumnSchema> getAllColumns() {

    List<ColumnSchema> columns = additionalDaoRepo.findAll();

    return columns;
  }

  // function to create a employee

  public boolean addEmployee(EmployeeDetails employeeDetails) {

    if (employeeDetails == null)
      return false;

    EmployeeDetails employeeDetails2 = daoRepo.save(employeeDetails);
    if (employeeDetails == null)
      return false;

    return true;

  }

  // function to update an employee

  @Transactional
  public boolean updateEmployee(Integer id, EmployeeDetails employeeDetails) {

    EmployeeDetails employeeDetails2 = daoRepo.findById(id).get();

    if (employeeDetails2 != null) {
      employeeDetails2.setEmpId(employeeDetails.getEmpId());
      employeeDetails2.setEmpName(employeeDetails.getEmpName());
      employeeDetails2.setAttributes(employeeDetails.getAttributes());

      EmployeeDetails emp = daoRepo.save(employeeDetails2);
      if (emp != null)
        return true;
    }

    return false;
  }

  // function to delete an employee

  @Transactional
  public boolean deleteEmp(Integer id) {

    EmployeeDetails employeeDetails = daoRepo.findById(id).get();
    if (employeeDetails != null) {
      daoRepo.delete(employeeDetails);
      return true;
    }

    return false;
  }

  // function to get data of all Employees

  public List<EmployeeDetails> getDetails2() {
    List<EmployeeDetails> employees = daoRepo.findAll();

    if (employees != null) {
      return employees;
    }

    return null;
  }

}
