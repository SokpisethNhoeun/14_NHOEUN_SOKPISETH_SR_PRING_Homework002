package org.mvcstructure.homework2.Repository;

import org.apache.ibatis.annotations.*;
import org.mvcstructure.homework2.Model.Entity.Student;
import org.mvcstructure.homework2.Model.Request.StudentRequest;

import java.util.List;
import java.util.Optional;

@Mapper
public interface StudentRepository {
    @Results(id = "studentMapper", value = {
            @Result(property = "studentId", column = "student_id"),
            @Result(property = "studentName", column = "student_name"),
            @Result(property = "phoneNumber", column = "phone_number"),
            @Result(property = "course" , column = "student_id" , many = @Many(select = "org.mvcstructure.homework2.Repository.CourseRepository.getCourseByStudentId"))


    })
    @Select("""
                select * from students limit #{size} offset #{offset};
            """)
    List<Student> getAllStudent(int offset, int size);


    @ResultMap("studentMapper")
    @Select("""
    select * from students where student_id=#{studentId};
""")
    Optional<Student> getStudentById(Long studentId);
    @ResultMap("studentMapper")
    @Select("""
    insert into students values (default,#{req.studentName} , #{req.email} , #{req.phoneNumber}) returning *;

""")
    Optional<Student> addStudent(@Param("req") StudentRequest request);

    @ResultMap("studentMapper")
    @Select("""
    update students set student_name = #{req.studentName} , email = #{req.email} , phone_number = #{req.phoneNumber} where student_id = #{studentId} returning *;
""")
    Optional<Student> updateStudent(Long studentId,@Param("req") StudentRequest request);

    @Delete("""
    delete from student_course where student_id=#{studentId};
""")
    int refreshStudentCourse(Long studentId);

    @Delete("""
    delete from students where student_id = #{studentId};
""")
    int deleteStudentById(Long studentId);


    @ResultMap("studentMapper")
    @Insert("""
                insert into student_course values (#{studentId}, #{courseId});
            """)
    void addStudentCourse(Long studentId, Long courseId);
}
