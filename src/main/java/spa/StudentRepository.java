package spa;


import org.springframework.data.jpa.repository.JpaRepository;

import spa.Student;

public interface StudentRepository extends JpaRepository<Student,Long> {

}

