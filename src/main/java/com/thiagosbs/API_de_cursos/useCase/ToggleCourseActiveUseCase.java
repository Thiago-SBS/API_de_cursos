package com.thiagosbs.API_de_cursos.useCase;

import com.thiagosbs.API_de_cursos.entity.CourseEntity;
import com.thiagosbs.API_de_cursos.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ToggleCourseActiveUseCase {

    @Autowired
    private CourseRepository courseRepository;

    public CourseEntity execute(Integer id){

        var course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso não encontrado"));

        course.setActive(!course.getActive());

        return courseRepository.save(course);
    }
}
