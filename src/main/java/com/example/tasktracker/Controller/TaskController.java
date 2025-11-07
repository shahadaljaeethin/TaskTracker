package com.example.tasktracker.Controller;

import com.example.tasktracker.Api.ApiResponse;
import com.example.tasktracker.Model.Task;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/task tracker")
public class TaskController {
ArrayList<Task> tasks = new ArrayList<>();

@PostMapping("/add")
public ApiResponse createTask(@RequestBody Task task){
tasks.add(task);
return new ApiResponse("new task added.");
}


}
