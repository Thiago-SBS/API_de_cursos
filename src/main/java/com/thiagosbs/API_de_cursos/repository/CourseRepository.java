package com.thiagosbs.API_de_cursos.repository;

import com.thiagosbs.API_de_cursos.entity.CourseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<CourseEntity, Integer> {
    List<CourseEntity> findByNameAndCategory(String name, String category);
    List<CourseEntity> findByName(String name);
    List<CourseEntity> findByCategory(String category);
}
