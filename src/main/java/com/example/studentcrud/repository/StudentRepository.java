package com.example.studentcrud.repository;

import com.example.studentcrud.model.Student;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentRepository {

    private final JdbcTemplate jdbcTemplate;

    public StudentRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Student> rowMapper = (rs, rowNum) -> new Student(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("email"),
            rs.getString("course")
    );

    // create
    public Student save(Student student){

        Integer id = jdbcTemplate.queryForObject(
                "insert into students(name, email, course) " +
                "values (?, ?, ?) returning id",
                Integer.class,
                student.getName(),
                student.getEmail(),
                student.getCourse()
        );
        return findById(id);
    }

    // read all
    public List<Student> findAll(){

        String sql = "select * from students order by id";

        return jdbcTemplate.query(sql, rowMapper);
    }

    // read by id
    public Student findById(Integer id){
        String sql = "select * from students where id = ?";

        List<Student> students = jdbcTemplate.query(sql, rowMapper, id);

        return students.isEmpty() ? null : students.get(0);
    }

    // update
    public int update(Student student){
        String sql = "update students set name=?, email=?, course=? where id=?";

        return jdbcTemplate.update(
                sql,
                student.getName(),
                student.getEmail(),
                student.getCourse(),
                student.getId()
        );
    }

    // delete
    public int delete(Integer id){
        String sql = "delete from students where id=?";

        return jdbcTemplate.update(sql, id);
    }
}
