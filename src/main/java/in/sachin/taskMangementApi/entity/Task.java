package in.sachin.taskMangementApi.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Task{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;
    @Enumerated(EnumType.STRING)
    private TaskPriorityEnum taskPriorityEnum;
    @Enumerated(EnumType.STRING)
    private TaskStatusEnum taskStatusEnum;
    private LocalDateTime localDateTime;

    public LocalDateTime getLocalDateTime() {
        return localDateTime;
    }

    public void setLocalDateTime(LocalDateTime localDateTime) {
        this.localDateTime = localDateTime;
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