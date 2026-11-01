package application;

import model.dao.DaoFactory;
import model.dao.DepartmentDao;
import model.dao.SellerDao;
import model.entities.Department;
import model.entities.Seller;

import java.time.LocalDate;
import java.util.List;

public class Program2 {
    static void main() {
        DepartmentDao departmentDao = DaoFactory.createDepartmentDao();

        IO.println("=== Test 1: department insert ===");
        Department newDepartment = new Department(null, "Music");
        departmentDao.insert(newDepartment);
        IO.println("Inserted! New id: " + newDepartment.getId());

        IO.println("\n=== Test 2: department update ===");
        Department dep = departmentDao.findById(1);
        dep.setName("Food");
        departmentDao.update(dep);
        IO.println("Update completed");

        IO.println("\n=== Test 3: department delete ===");
        int id = Integer.parseInt(IO.readln("Enter id for delete: "));
        departmentDao.deleteById(id);
        IO.println("Delete completed");

        IO.println("\n=== Test 4: department findById ===");
        Department dep2 = departmentDao.findById(1);
        IO.println(dep2);

        IO.println("\n=== Test 5: findAll ===");
        List<Department> list = departmentDao.findAll();
        for(Department d: list){
            IO.println(d);
        }
    }
}
