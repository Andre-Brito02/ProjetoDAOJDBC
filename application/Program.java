package application;

import model.dao.DaoFactory;
import model.dao.SellerDao;
import model.entities.Department;
import model.entities.Seller;

import java.time.LocalDate;
import java.util.List;

public class Program {
    static void main() {

        SellerDao sellerDao = DaoFactory.createSellerDao();
        Seller seller = sellerDao.findById(3);
        IO.println("=== Test 1: seller findById ===");
        IO.println(seller);

        IO.println("\n=== Test 2: seller findByDepartment ===");
        Department department = new Department(2, null);
        List<Seller> list = sellerDao.findByDepartment(department);
        for(Seller obj: list){
            IO.println(obj);
        }

        IO.println("\n=== Test 3: seller findAll ===");
        list = sellerDao.findAll();
        for(Seller obj: list){
            IO.println(obj);
        }

        IO.println("\n=== Test 4: seller insert ===");
        Seller newSeller = new Seller(null, "Greg", "greg@gmail.com", LocalDate.now(), 4000.0, department);
        sellerDao.insert(newSeller);
        IO.println("Inserted! New id = " + newSeller.getId());

        IO.println("\n=== Test 5: seller update ===");
        seller = sellerDao.findById(1);
        seller.setName("Martha Wayne");
        sellerDao.update(seller);
        IO.println("Update completed");

        IO.println("\n=== Test 6: seller delete ===");
        int id = Integer.parseInt(IO.readln("Enter id for delete test: "));
        sellerDao.deleteById(id);
        IO.println("Delete completed");
    }
}
