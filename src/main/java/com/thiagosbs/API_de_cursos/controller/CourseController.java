package com.thiagosbs.API_de_cursos.controller;

import com.thiagosbs.API_de_cursos.dto.CourseFilterDTO;
import com.thiagosbs.API_de_cursos.entity.CourseEntity;
import com.thiagosbs.API_de_cursos.useCase.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/course")
public class CourseController {

    @Autowired
    private CreateCourseUseCase createCourseUseCase;

    @Autowired
    private UpdateCurseUseCase updateCurseUseCase;

    @Autowired
    private CoursesListUseCase coursesListUseCase;

    @Autowired
    private DeleteCourseUseCase deleteCourseUseCase;

    @Autowired
    private ToggleCourseActiveUseCase toggleCourseActiveUseCase;

    @PostMapping()
    public ResponseEntity<Object> createCourse(@RequestBody CourseEntity courseEntity) {
        try {
            var result = this.createCourseUseCase.execute(courseEntity);
            return ResponseEntity.ok().body(result);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping()
    public List<CourseEntity> courseList(@RequestBody CourseFilterDTO filter) {
        return this.coursesListUseCase.execute(filter);
    }

    @PutMapping("/{id}")
    public CourseEntity updateCourse(@PathVariable Integer id, @RequestBody CourseEntity courseEntity) {
        return this.updateCurseUseCase.execute(id, courseEntity);
    }

    @DeleteMapping("/{id}")
    public void deleteCourse(@PathVariable Integer id) {
        this.deleteCourseUseCase.execute(id);
    }

    @PatchMapping("/{id}/active")
    public CourseEntity toggleActive(@PathVariable Integer id){
        return this.toggleCourseActiveUseCase.execute(id);
    }
}
