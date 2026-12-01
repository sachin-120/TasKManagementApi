package in.sachin.taskMangementApi.dtos;

import in.sachin.taskMangementApi.entity.TaskPriorityEnum;
import in.sachin.taskMangementApi.entity.TaskStatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;

@Schema(description = "Response object containing task details")
public class TaskResponseDto {

    @Schema(
            description = "Unique identifier of the task",
            example = "1"
    )
    private Long id;

    @Schema(
            description = "Title of the task",
            example = "Complete Spring Boot Project"
    )
    private String title;

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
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

    public LocalDateTime getLocalDateTime() {
        return localDateTime;
    }

    public void setLocalDateTime(LocalDateTime localDateTime) {
        this.localDateTime = localDateTime;
    }

    @Schema(
            description = "Detailed description of the task",
            example = "Implement CRUD operations using Spring Boot"
    )
    private String description;

    @Schema(
            description = "Priority level of the task",
            example = "HIGH"
    )
    private TaskPriorityEnum taskPriorityEnum;

    @Schema(
            description = "Current status of the task",
            example = "PENDING"
    )
    private TaskStatusEnum taskStatusEnum;

    @Schema(
            description = "Date and time when the task was created",
            example = "2026-12-01T10:30:00"
    )
    private LocalDateTime localDateTime;

    // Keep your existing constructors, getters and setters.
}