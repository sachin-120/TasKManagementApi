package in.sachin.taskMangementApi.dtos;

import in.sachin.taskMangementApi.entity.TaskPriorityEnum;
import in.sachin.taskMangementApi.entity.TaskStatusEnum;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class TaskRequestDto{

    @NotBlank
    private String title;
    @NotBlank
    @Size(max=100,message="Title Cannot Excced 100 Character")
    private String description;
    @NotNull(message = "Priority is required")
    private TaskPriorityEnum taskPriorityEnum;

    @NotNull(message = "Task status is required")
    private TaskStatusEnum taskStatusEnum;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TaskPriorityEnum getTaskPriorityEnum() {
        return taskPriorityEnum;
    }

    public void setTaskPriorityEnum(TaskPriorityEnum taskPriorityEnum) {
        this.taskPriorityEnum = taskPriorityEnum;
    }

    public TaskStatusEnum getTaskStatusEnum() {
        return taskStatusEnum;
    }

    public void setTaskStatusEnum(TaskStatusEnum taskStatusEnum) {
        this.taskStatusEnum = taskStatusEnum;
    }
}
