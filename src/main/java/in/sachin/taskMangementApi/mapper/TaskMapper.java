package in.sachin.taskMangementApi.mapper;


import in.sachin.taskMangementApi.dtos.TaskRequestDto;
import in.sachin.taskMangementApi.dtos.TaskResponseDto;
import in.sachin.taskMangementApi.entity.Task;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper{

    public Task toEntity(TaskRequestDto taskRequestDto){
        Task task=new Task();

        task.setTitle(taskRequestDto.getTitle());
        task.setDescription(taskRequestDto.getDescription());
        task.setTaskPriorityEnum(taskRequestDto.getTaskPriorityEnum());
        task.setTaskStatusEnum(taskRequestDto.getTaskStatusEnum());

        return task;
    }

    public TaskResponseDto toResponse(Task task){
        TaskResponseDto taskResponseDto=new TaskResponseDto();

        taskResponseDto.setId(task.getId());
        taskResponseDto.setTitle(task.getTitle());
        taskResponseDto.setDescription(task.getDescription());
        taskResponseDto.setTaskPriorityEnum(task.getTaskPriorityEnum());
        taskResponseDto.setTaskStatusEnum(task.getTaskStatusEnum());
        taskResponseDto.setLocalDateTime(task.getLocalDateTime());

        return taskResponseDto;
    }


}
