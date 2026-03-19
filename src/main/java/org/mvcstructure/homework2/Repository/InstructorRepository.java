package org.mvcstructure.homework2.Repository;

import org.apache.ibatis.annotations.*;
import org.mvcstructure.homework2.Model.Entity.Instructor;
import org.mvcstructure.homework2.Model.Request.InstructorRequest;

import java.util.List;
import java.util.Optional;

@Mapper
public interface InstructorRepository {

    @Results(id = "instructorMapper", value = {
            @Result(property = "instructorId", column = "instructor_id"),
            @Result(property = "instructorName", column = "instructor_name")
    })
    @Select("""
                select * from instructors limit #{size} offset #{offset}
            """)
    List<Instructor> getAllInstructor(int offset, int size);

    @ResultMap("instructorMapper")
    @Select("""
                select * from instructors where instructor_id = #{instructorId}
            """)
    Optional<Instructor> getInstructorById(Long instructorId);

    @ResultMap("instructorMapper")
    @Select("""
            insert into instructors values (default,#{req.instructorName},#{req.email}) returning *;
            """)
    Instructor addInstructor(@Param("req") InstructorRequest request);

    @Delete("""
            delete from instructors where instructor_id = #{instructorId}
            """)
    int deleteInstructorById(Long instructorId);

    @ResultMap("instructorMapper")
    @Select("""
                update instructors set instructor_name = #{req.instructorName} , email = #{req.email} where instructor_id = #{instructorId} returning *;
            """)
    Optional<Instructor> updateInstructor(Long instructorId, @Param("req") InstructorRequest request);
}
