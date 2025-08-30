package com.jayinc.spring_jdbc_example.dao;

import com.jayinc.spring_jdbc_example.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {

    public JdbcTemplate getJdbc() {
        return jdbc;
    }

    @Autowired
    public void setJdbc(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private JdbcTemplate jdbc ;

    public void save(Student student) {
        String sql = "insert into student(rollno,name,marks)values(?,?,?)";
       int rows =  jdbc.update(sql, student.getRollNo(), student.getName(), student.getMarks());
        System.out.println(rows + " Rows affected");
    }

    public List<Student> findAll() {
        var rowMapper = new RowMapper<Student>() {
            @Override
            public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
                var s = new Student();
                s.setRollNo(rs.getInt("rollno"));
                s.setName(rs.getString("name"));
                s.setMarks(rs.getInt("marks"));

                return s;
            }
        };
        return jdbc.query("select rollno, name, marks from student", rowMapper);

    }
}
