package application;

import model.dao.DaoFactory;
import model.dao.SellerDao;
import model.entities.Department;
import model.entities.Seller;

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
    }
}
