package com.thiagosbs.API_de_cursos.useCase;

import com.thiagosbs.API_de_cursos.entity.CourseEntity;
import com.thiagosbs.API_de_cursos.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CreateCourseUseCase {

    @Autowired
    private CourseRepository courseRepository;

    public CourseEntity execute(CourseEntity courseEntity) {
        return this.courseRepository.save(courseEntity);
    }
}
