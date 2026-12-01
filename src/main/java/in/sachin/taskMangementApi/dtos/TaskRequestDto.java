package in.sachin.taskMangementApi.dtos;

import in.sachin.taskMangementApi.entity.TaskPriorityEnum;
import in.sachin.taskMangementApi.entity.TaskStatusEnum;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

public class TaskRequestDto{

    private String title;
    private String description;
    private TaskPriorityEnum taskPriorityEnum;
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
