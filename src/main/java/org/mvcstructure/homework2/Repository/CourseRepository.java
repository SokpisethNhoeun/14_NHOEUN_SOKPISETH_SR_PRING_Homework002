package org.mvcstructure.homework2.Repository;

import org.apache.ibatis.annotations.*;
import org.mvcstructure.homework2.Model.Entity.Course;
import org.mvcstructure.homework2.Model.Request.CourseRequest;

import java.util.List;
import java.util.Optional;

@Mapper
public interface CourseRepository {

    @Results(id = "courseMapper", value = {
            @Result(property = "courseId", column = "course_id"),
            @Result(property = "courseName", column = "course_name"),
            @Result(property = "instructor", column = "instructor_id",
                    one = @One(select = "org.mvcstructure.homework2.Repository.InstructorRepository.getInstructorById")
            ),
    })
    @Select("""
                select * from courses limit #{size} offset #{offset};
            """)
    List<Course> getAllCourse(int offset, int size);

    @ResultMap("courseMapper")
    @Select("""
select * from courses where course_id= #{courseId};
""")
    Optional<Course> getCourseById(Long courseId);

    @Delete("""
    delete from courses where course_id= #{courseId};
""")
    int deleteCourseById(Long courseId);


    @ResultMap("courseMapper")
    @Select("""
    insert into courses values (default, #{req.courseName}, #{req.description}, #{req.instructorId}) returning *;
""")
    Optional<Course> addCourse(@Param("req") CourseRequest request);


    @ResultMap("courseMapper")
    @Select("""
    update courses set course_name = #{req.courseName}, instructor_id = #{req.instructorId} , description = #{req.description} where course_id = #{courseId} returning *;
""")
    Optional<Course> updateCourse(Long courseId,@Param("req") CourseRequest request);


    @ResultMap("courseMapper")
    @Select("""
select c.* from
students s
inner join student_course sc
on s.student_id = sc.student_id
         inner join courses c
         on c.course_id = sc.course_id
where s.student_id = #{studentId};
""")
    List<Course> getCourseByStudentId(Long studentId);



}
