package in.sachin.taskMangementApi.respository;

import in.sachin.taskMangementApi.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;


public interface TaskRepository extends JpaRepository<Task,Long> {

}