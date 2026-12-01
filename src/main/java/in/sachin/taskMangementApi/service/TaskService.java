package in.sachin.taskMangementApi.service;

import in.sachin.taskMangementApi.annotation.TrackExecution;
import in.sachin.taskMangementApi.dtos.TaskRequestDto;
import in.sachin.taskMangementApi.dtos.TaskResponseDto;
import in.sachin.taskMangementApi.entity.Task;
import in.sachin.taskMangementApi.mapper.TaskMapper;
import in.sachin.taskMangementApi.respository.TaskRepository;
import org.springframework.stereotype.Service;

import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService{

    private TaskRepository taskRepository;
    private TaskMapper taskMapper;


    public TaskService(TaskRepository taskRepository,TaskMapper taskMapper){
        this.taskRepository=taskRepository;
        this.taskMapper=taskMapper;
    }

    @TrackExecution("Create_Task")
    public TaskResponseDto createTask(TaskRequestDto taskRequestDto){
        Task task=taskMapper.toEntity(taskRequestDto);

        Task saveTask=taskRepository.save(task);

        TaskResponseDto response=taskMapper.toResponse(saveTask);

        return response;
    }
    //-------------

    public TaskResponseDto updateTask(Long id,TaskRequestDto taskRequestDto){
        Optional<Task> task=taskRepository.findById(id);

        if(task.isPresent()){
            Task updateTask=task.get();

            updateTask.setTitle(taskRequestDto.getTitle());
            updateTask.setDescription(taskRequestDto.getDescription());
            updateTask.setTaskStatusEnum(taskRequestDto.getTaskStatusEnum());
            updateTask.setTaskPriorityEnum(taskRequestDto.getTaskPriorityEnum());

            Task savedTask = taskRepository.save(updateTask);

            return taskMapper.toResponse(savedTask);
        }

        throw new RuntimeException("Track Not Find With This Id"+id);

    }

    //-------------

    public List<TaskResponseDto> getAllTask(){
        List<Task> getAllSaveTask=taskRepository.findAll();
        List<TaskResponseDto> listTask=new ArrayList<>();

        for(int i=0;i<getAllSaveTask.size();i++){
            TaskResponseDto taskResponseDto=taskMapper.toResponse(getAllSaveTask.get(i));
            listTask.add(taskResponseDto);
        }

        return listTask;
    }

    public TaskResponseDto getByTaskId(Long id){
        Optional<Task> getId=taskRepository.findById(id);

        if(getId.isPresent()){
            TaskResponseDto taskResponseDto=taskMapper.toResponse(getId.get());
            return taskResponseDto;
        }

        throw new RuntimeException("Track Not Find With This Id"+id);
    }

    public void deleteTask(Long id){
        Optional<Task> task=taskRepository.findById(id);

        if(task.isPresent()){
            taskRepository.delete(task.get());
            return;
        }

        throw new RuntimeException("No User Found:"+id);
    }


}
