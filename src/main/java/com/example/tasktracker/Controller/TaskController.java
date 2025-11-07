package com.example.tasktracker.Controller;

import com.example.tasktracker.Api.ApiResponse;
import com.example.tasktracker.Model.Task;
import org.springframework.web.bind.annotation.*;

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
@GetMapping("/get")
public ArrayList<Task> getTasks(){
return tasks;
}
@PutMapping("/set/{index}")
public ApiResponse updateTask(@PathVariable int index,@RequestBody Task updatedTask){
if(index>=tasks.size()) return new ApiResponse("index wrong");
else if(tasks.isEmpty()) return new ApiResponse("you have no tasks yet.");
tasks.set(index,updatedTask);
return new ApiResponse("updated seccessfully.");
}
@DeleteMapping("/delete/{index}")
public ApiResponse deleteTask(@PathVariable int index){
    if(index>=tasks.size()) return new ApiResponse("index wrong");
    tasks.remove(index);
    return new ApiResponse("delete done");
}
@PutMapping("/set/status/{index}")
public ApiResponse switchStatus(@PathVariable int index){
    if(index>=tasks.size()) return new ApiResponse("index wrong");
    tasks.get(index).setStatus(!tasks.get(index).isStatus());
    return new ApiResponse("done");
}
@GetMapping("/get/search/{title}")
public Task search(@PathVariable String title){
for(Task t:tasks) if(t.getTitle().equalsIgnoreCase(title)) return t;
return null;
}
}
