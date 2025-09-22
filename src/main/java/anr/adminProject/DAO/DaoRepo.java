package anr.adminProject.DAO;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import anr.adminProject.Entity.EmployeeDetails;


@Repository
public interface DaoRepo extends JpaRepository<EmployeeDetails,Integer>{


     // @Query(nativeQuery = true,value = "ALTER table EmployeeDetails ADD COLUMN :n VARCHAR")
     // public void addColumn(@Param("colName")String colName);
}


