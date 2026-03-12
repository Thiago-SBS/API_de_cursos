package com.thiagosbs.API_de_cursos.useCase;

import com.thiagosbs.API_de_cursos.dto.CourseFilterDTO;
import com.thiagosbs.API_de_cursos.entity.CourseEntity;
import com.thiagosbs.API_de_cursos.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoursesListUseCase {

    @Autowired
    private CourseRepository courseRepository;

    public List<CourseEntity> execute(CourseFilterDTO filter) {

        if(filter.getName() != null && filter.getCategory() != null){
            return courseRepository.findByNameAndCategory(
                    filter.getName(),
                    filter.getCategory()
            );
        }

        if(filter.getName() != null){
            return courseRepository.findByName(filter.getName());
        }

        if(filter.getCategory() != null){
            return courseRepository.findByCategory(filter.getCategory());
        }

        return this.courseRepository.findAll();
    }
}
