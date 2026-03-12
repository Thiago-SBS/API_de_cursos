package com.thiagosbs.API_de_cursos.useCase;

import com.thiagosbs.API_de_cursos.entity.CourseEntity;
import com.thiagosbs.API_de_cursos.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class UpdateCurseUseCase {

    @Autowired
    private CourseRepository courseRepository;

    public CourseEntity execute(Integer id, CourseEntity courseEntity) {
        var course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso não encontrado"));

        course.setName(courseEntity.getName());
        course.setCategory(courseEntity.getCategory());
        course.setUpdatedAt(new Date());

        return courseRepository.save(course);
    }
}
