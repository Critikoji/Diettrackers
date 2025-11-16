// handles how the API responds to requests (response wrapper)

package com.team26.diettracker.Utility;

public class ApiResponse<T>{ // just using T as a placeholder for the object type that the data will be
    private boolean success;
    private String message;
    private T data;


    public ApiResponse(boolean success, String message, T data){
        this.success = success;
        this.message = message;
        this.data = data;
    }

    public ApiResponse(boolean success, String message){
        this(success,message,null);
    }

    /*the getters & setters
    
    Feel free to tidy this up if it makes it easier for you to read, 
    I just prefer to separate the curly brackets rather than have them on a single line.

    */ 

    public boolean isSuccess(){
        return success;
    }
    public void setSuccess(boolean success){
        this.success = success;
    }


    public String getMessage(){
        return message;
    }
    public void setMessage(String message){
        this.message = message;
    }


    public T getData(){
        return data;
    }
    public void setData(T data){
        this.data = data;
    }
}