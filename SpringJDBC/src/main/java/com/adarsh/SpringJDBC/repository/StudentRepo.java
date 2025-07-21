package com.adarsh.SpringJDBC.repository;

import com.adarsh.SpringJDBC.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepo {

    private JdbcTemplate jdbc;

    public JdbcTemplate getJdbc() {
        return jdbc;
    }

    @Autowired // spring will initilize it and take care of it
    public void setJdbc(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void save(Student student) {
        String sql = "insert into student( rollno , name , marks ) values ( ?,?,? )";
        int rows = jdbc.update( sql,student.getRollNo() , student.getName() , student.getMarks() );
        System.out.println(rows + " effected ");
    }

    public List<Student> findAll() {
        String sql = "select * from student";
        return jdbc.query(sql, ( rs , n ) -> {
            Student stu = new Student();
            stu.setRollNo( rs.getInt("rollno"));
            stu.setName( rs.getString("name") );
            stu.setMarks( rs.getInt("marks") );
            return stu;
        });
    }
}
