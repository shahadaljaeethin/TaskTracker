package com.example.tasktracker.Model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Task {
private String ID,title,description;
private boolean status;
}
