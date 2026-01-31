package com.example.employee.logo.controller;

import com.example.employee.logo.dto.FilterStateDto;
import com.example.employee.logo.service.FilterStateService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.http.HttpStatus;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("api/filter")
@RequiredArgsConstructor

public class FilterStateController {
    private final FilterStateService filterStateService;

    @GetMapping("/get")
    public  ResponseEntity<?> getFilterData(){
        try{
            List<FilterStateDto> filterStateDtoList = filterStateService.getFilterData();
            return ResponseEntity.ok(filterStateDtoList);
        }
        catch(Exception e){
          return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                  .body("Something went wrong while fetching employees");
        }
    }

    @PutMapping("/save")
    public ResponseEntity<?> saveState(@RequestBody FilterStateDto dto) {
        if(dto.getFilterState()==null || dto.getFilterState().isEmpty()){
            return ResponseEntity.badRequest().body("No Filter or Sort applied");
        }
       FilterStateDto savedDto = filterStateService.saveFilterState(dto);
       return ResponseEntity.ok(savedDto);

    }
}


