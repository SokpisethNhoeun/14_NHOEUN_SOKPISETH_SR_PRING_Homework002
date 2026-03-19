-- 1. instructors
INSERT INTO instructors (instructor_id, instructor_name, email)
VALUES (1, 'Dr. Alice Johnson', 'alice@university.edu'),
       (2, 'Prof. Bob Smith', 'bob@university.edu'),
       (3, 'Dr. Carol Williams', 'carol@university.edu'),
       (4, 'Prof. David Lee', 'david@university.edu'),
       (5, 'Dr. Emma Brown', 'emma@university.edu');

-- 2. students
INSERT INTO students (student_id, student_name, email, phone_number)
VALUES (1, 'John Doe', 'john@student.edu', '555-0101'),
       (2, 'Jane Smith', 'jane@student.edu', '555-0102'),
       (3, 'Tom Brown', 'tom@student.edu', '555-0103'),
       (4, 'Sara Lee', 'sara@student.edu', '555-0104'),
       (5, 'Chris Evans', 'chris@student.edu', '555-0105'),
       (6, 'Mia Turner', 'mia@student.edu', '555-0106'),
       (7, 'James Wilson', 'james@student.edu', '555-0107'),
       (8, 'Lily Anderson', 'lily@student.edu', '555-0108');

-- 3. courses
INSERT INTO courses (course_id, course_name, description, instructor_id)
VALUES (1, 'Database Systems', 'Intro to relational databases', 1),
       (2, 'Web Development', 'HTML, CSS, JavaScript basics', 2),
       (3, 'Data Structures', 'Arrays, trees, graphs and more', 1),
       (4, 'Machine Learning', 'Supervised and unsupervised ML', 3),
       (5, 'Networking', 'TCP/IP, DNS, and protocols', 4),
       (6, 'Cybersecurity', 'Threats, encryption, defense', 5);

-- 4. student_course (15 records)
INSERT INTO student_course (student_id, course_id)
VALUES (1, 1), -- John   → Database Systems
       (1, 2), -- John   → Web Development
       (1, 3), -- John   → Data Structures
       (2, 1), -- Jane   → Database Systems
       (2, 4), -- Jane   → Machine Learning
       (3, 2), -- Tom    → Web Development
       (3, 5), -- Tom    → Networking
       (4, 3), -- Sara   → Data Structures
       (4, 6), -- Sara   → Cybersecurity
       (5, 4), -- Chris  → Machine Learning
       (5, 5), -- Chris  → Networking
       (6, 6), -- Mia    → Cybersecurity
       (7, 1), -- James  → Database Systems
       (8, 2), -- Lily   → Web Development
       (8, 4); -- Lily   → Machine Learning