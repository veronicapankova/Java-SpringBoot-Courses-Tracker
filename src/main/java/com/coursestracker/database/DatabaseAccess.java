package com.coursestracker.database;

import com.coursestracker.beans.User;
import com.coursestracker.beans.Course;
import com.coursestracker.beans.CourseCategory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DatabaseAccess {

    @Autowired
    protected NamedParameterJdbcTemplate jdbc;

//    public Long getLastId(){
//        MapSqlParameterSource namedParameters = new MapSqlParameterSource();
//        String query = "SELECT MAX(COURSE_ID) FROM COURSES;";
//        return jdbc.queryForObject(query, namedParameters, Long.class);
//    }

    public void insertCourse(Course course){
        MapSqlParameterSource namedParameters = new MapSqlParameterSource();
        String query = "INSERT INTO COURSES (COURSE_TITLE, CATEGORY, " +
                "INSTRUCTOR, PRICE, DURATION, PLATFORM, DESCRIPTION) VALUES(" +
                ":title, :category, :instructor, :price, :hours, :platform, :description)";

        //course.setCourseId(this.getLastId() + 1);

        //namedParameters.addValue("id", course.getCourseId());
        namedParameters.addValue("title", course.getCourseTitle());
        namedParameters.addValue("category", course.getCourseCategory());
        namedParameters.addValue("instructor", course.getInstructor());
        namedParameters.addValue("price", course.getPrice());
        namedParameters.addValue("hours", course.getHours());
        namedParameters.addValue("platform", course.getPlatform());
        namedParameters.addValue("description", course.getDescription());

        int rowsAffected = jdbc.update(query, namedParameters);
        if(rowsAffected > 0){
            System.out.println("Course " + course.getCourseId() +
                    " was inserted into the database.");
        }
    }

    public void updateCourse(Long course_id, Double price){
        MapSqlParameterSource namedParameters = new MapSqlParameterSource();
        String query = "UPDATE COURSES SET PRICE = :price WHERE COURSE_ID = :id";

        namedParameters.addValue("id", course_id);
        namedParameters.addValue("price", price);

        int rowsAffected = jdbc.update(query, namedParameters);
        if (rowsAffected > 0){
            System.out.println("The course " + course_id + " was updated.");
        }
    }

    public void deleteCourse(Long id){
        MapSqlParameterSource namedParameters = new MapSqlParameterSource();
        String query = "DELETE FROM COURSES WHERE COURSE_ID = :id";
        namedParameters.addValue("id", id);

        int affectedRows = jdbc.update(query, namedParameters);
        if(affectedRows > 0){
            System.out.println("Course " + id + " was deleted from the database.");
        }
    }

    public List<Course> getCourses(){
        String query = "SELECT * FROM COURSES";
        return jdbc.query(query, new BeanPropertyRowMapper<Course>(Course.class));
    }

    public List<CourseCategory> getCourseCategories(){
        String query = "SELECT * FROM COURSE_CATEGORIES";
        return jdbc.query(query,
                new BeanPropertyRowMapper<CourseCategory>(CourseCategory.class));
    }

    public List<Course> getCourseById(Long id){
        MapSqlParameterSource namedParameters = new MapSqlParameterSource();
        String query = "SELECT * FROM COURSES WHERE COURSE_ID = :id";

        namedParameters.addValue("id", id);
        return jdbc.query(query, namedParameters,
                new BeanPropertyRowMapper<Course>(Course.class));
    }

    public User findUserAccount(String email){
        MapSqlParameterSource namedParameters = new MapSqlParameterSource();
        String query = "SELECT * FROM sec_user where email = :email";

        namedParameters.addValue("email", email);

        try{
            return jdbc.queryForObject(query, namedParameters,
                    new BeanPropertyRowMapper<User>(User.class));
        } catch(EmptyResultDataAccessException e){
            return null;
        }
    }

    public List<String> getRolesById(Long userId){
        MapSqlParameterSource namedParameters = new MapSqlParameterSource();
        String query = "SELECT sec_role.roleName "
                + "FROM user_role, sec_role "
                + "WHERE user_role.roleId = sec_role.roleId "
                + "AND userId = :userId";

        namedParameters.addValue("userId", userId);

        return jdbc.queryForList(query, namedParameters, String.class);
    }
}
