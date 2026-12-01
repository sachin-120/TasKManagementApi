package in.sachin.taskMangementApi.controller;

import in.sachin.taskMangementApi.dtos.TaskRequestDto;
import in.sachin.taskMangementApi.dtos.TaskResponseDto;
import in.sachin.taskMangementApi.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/task")
public class TaskController {

    private TaskService taskService;
    public TaskController(TaskService taskService){
        this.taskService=taskService;
    }

    @PostMapping
    public ResponseEntity<TaskResponseDto> createTasks(@Valid @RequestBody TaskRequestDto taskRequestDto){
        return ResponseEntity.ok(taskService.createTask(taskRequestDto));
    }
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDto> getTaskById(@PathVariable Long id){
        return ResponseEntity.ok(taskService.getByTaskId(id));
    }

    @GetMapping
    public ResponseEntity<List<TaskResponseDto>> getAllTasks(){
        return ResponseEntity.ok(taskService.getAllTask());
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id){
        taskService.deleteTask(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDto> updateTask(@PathVariable long id,@Valid @RequestBody TaskRequestDto taskRequestDto){

        return ResponseEntity.ok(taskService.updateTask(id,taskRequestDto));

    }

}