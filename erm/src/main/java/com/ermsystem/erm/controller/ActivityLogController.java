package com.ermsystem.erm.controller;

import com.ermsystem.erm.dto.ActivityLogResponse;
import com.ermsystem.erm.service.ActivityLogService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activity")
public class ActivityLogController {

    private final ActivityLogService activityLogService;
    public ActivityLogController(ActivityLogService activityLogService) {
        this.activityLogService = activityLogService;
    }

    //  GET ALL LOGS
    @GetMapping("/all")
    public ResponseEntity<List<ActivityLogResponse>> allLogs(){
        return ResponseEntity.ok(activityLogService.getAll());
    }

    // FILTERED BY CATEGORY
    @GetMapping("/category/{category}")
    public ResponseEntity<List<ActivityLogResponse>> filter(@PathVariable String category){
        return ResponseEntity.ok(activityLogService.getByCategory(category));
    }


    // FILTERED BY MRN
    @GetMapping("/by-patient")
    public ResponseEntity<List<ActivityLogResponse>> getLogs(@RequestParam("mrn") String mrn){
        return ResponseEntity.ok(activityLogService.getLogs(mrn));
    }


}


