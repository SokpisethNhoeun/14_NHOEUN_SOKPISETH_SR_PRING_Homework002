Create table if not exists students (
    student_id serial primary key ,
    student_name varchar (255) not null ,
    email varchar(255) unique not null ,
    phone_number varchar(50) unique not null
);

Create table if not exists instructors (
    instructor_id serial primary key ,
    instructor_name varchar(255) not null ,
    email varchar(255) unique not null
);

create table if not exists courses (
    course_id serial primary key ,
    course_name varchar(255) not null  unique ,
    description varchar(255),
    instructor_id int  references instructors (instructor_id) on update cascade on delete cascade


);



create table  student_course (
    student_id int references students (student_id) on update cascade on delete cascade ,
    course_id int references courses(course_id) on update cascade on delete cascade ,
    primary key (student_id,course_id)
);






