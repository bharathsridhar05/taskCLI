package com.example.demo.util;

import com.example.demo.model.Task;
import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * @author bharathsridharan
 */
public class FileUtil {

    private static final ObjectMapper mapper = new ObjectMapper();
    public List<Task> readTasks(String filePath) {
        try {
            if(!Files.exists(Paths.get(filePath))) {
                return new ArrayList<>();
            }
            return mapper.readValue(new File(filePath), new TypeReference<List<Task>>() {})
        } catch (Exception e) {
            System.out.println("Error reading tasks" + e.getMessage());
            return new ArrayList<>();
        }
    }

    public void writeTasks(String filePath, List<Task> tasks) {
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(filePath), tasks);
        } catch (Exception e) {
            System.out.println("Error writing tasks: " + e.getMessage());
        }
    }
}
