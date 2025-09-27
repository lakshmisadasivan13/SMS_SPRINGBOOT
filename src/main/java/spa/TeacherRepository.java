package spa;

import org.springframework.data.jpa.repository.JpaRepository;

import spa.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher,Long>{

}