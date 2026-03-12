package com.thiagosbs.API_de_cursos.useCase;

import com.thiagosbs.API_de_cursos.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeleteCourseUseCase {

    @Autowired
    private CourseRepository courseRepository;

    public void execute(Integer id){

        var course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso não encontrado"));

        courseRepository.delete(course);
    }
}
