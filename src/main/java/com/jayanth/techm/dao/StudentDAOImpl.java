package com.jayanth.techm.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.jayanth.techm.model.Student;

@Repository
public class StudentDAOImpl implements StudentDAO {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public int addStudent(Student student) {

		String sql = "insert into student(sname,semail) values(?,?)";

		int count = jdbcTemplate.update(sql, new Object[] { student.getName(), student.getEmail() });
		return count;
	}

	@Override
	public List<Student> getStudents() {
		String sql = "select * from student";

		List<Student> students = jdbcTemplate.query(sql, new RowMapper() {

			@Override
			public Student mapRow(ResultSet rs, int rowNum) throws SQLException {

				Student student = new Student();
				student.setId(rs.getInt("sid"));
				student.setName(rs.getString("sname"));
				student.setEmail(rs.getString("semail"));
				return student;
			}
		});
		return students;
	}

}
