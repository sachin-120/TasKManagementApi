package in.sachin.taskMangementApi.dtos;


import in.sachin.taskMangementApi.entity.TaskPriorityEnum;
import in.sachin.taskMangementApi.entity.TaskStatusEnum;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.time.LocalDateTime;

public class TaskResponseDto{

    private Long id;
    private String title;
    private String description;
    private TaskPriorityEnum taskPriorityEnum;
    private TaskStatusEnum taskStatusEnum;
    private LocalDateTime localDateTime;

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

    public LocalDateTime getLocalDateTime() {
        return localDateTime;
    }

    public void setLocalDateTime(LocalDateTime localDateTime) {
        this.localDateTime = localDateTime;
    }
}