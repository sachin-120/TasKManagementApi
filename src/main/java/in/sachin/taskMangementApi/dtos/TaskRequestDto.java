package in.sachin.taskMangementApi.dtos;

import in.sachin.taskMangementApi.entity.TaskPriorityEnum;
import in.sachin.taskMangementApi.entity.TaskStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Schema(description = "Request object for creating or updating a task")
public class TaskRequestDto{

    @NotBlank
    @Size(min = 3, max = 100)
    @Schema(
            description = "Title of the task",
            example = "Complete Spring Boot Project"
    )
    private String title;

    @Schema(
            description = "Detailed description of the task",
            example = "Implement CRUD operations using Spring Boot"
    )
    private String description;

    @NotNull
    @Schema(
            description = "Priority level of the task",
            example = "HIGH"
    )
    private TaskPriorityEnum taskPriorityEnum;

    @NotNull
    @Schema(
            description = "Current status of the task",
            example = "PENDING"
    )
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

    // Keep your existing constructors, getters and setters.
}