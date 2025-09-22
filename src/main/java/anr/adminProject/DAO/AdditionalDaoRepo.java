package anr.adminProject.DAO;

import org.springframework.data.jpa.repository.JpaRepository;

import anr.adminProject.Entity.ColumnSchema;

public interface AdditionalDaoRepo extends JpaRepository<ColumnSchema,Integer>{
    
    
}
