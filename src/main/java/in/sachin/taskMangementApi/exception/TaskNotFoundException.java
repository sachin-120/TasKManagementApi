package in.sachin.taskMangementApi.exception;

public class TaskNotFoundException extends RuntimeException{

    public TaskNotFoundException(String msg){
        super(msg);
    }

}
