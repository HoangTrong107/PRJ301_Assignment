package dao;

import model.Employee;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    /**
     * mode: 0 = contains, 1 = startsWith, 2 = endsWith
     * name null/empty -> trả toàn bộ.
     */
    // dao/EmployeeDAO.java
public List<Employee> searchByName(String name, Integer mode) throws Exception {
    List<Employee> list = new ArrayList<>();

    boolean valid = name != null && !name.isBlank()
                    && mode != null && mode >= 0 && mode <= 2;

    // Nếu không nhập tiêu chí hợp lệ -> trả về rỗng
    if (!valid) return list;

    String sql = "SELECT eid, ename FROM Employee WHERE ename LIKE ?";

    try (Connection con = DBContext.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        String kw = name.trim();
        switch (mode) {
            case 0 -> kw = "%" + kw + "%"; // contains
            case 1 -> kw = kw + "%";       // startsWith
            case 2 -> kw = "%" + kw;       // endsWith
        }
        ps.setString(1, kw);

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Employee(rs.getInt(1), rs.getString(2)));
            }
        }
    }
    return list;
}
}
